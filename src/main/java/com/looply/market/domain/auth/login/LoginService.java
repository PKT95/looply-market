package com.looply.market.domain.auth.login;

import com.looply.market.config.jwt.JwtProvider;
import com.looply.market.domain.auth.login.dto.LoginRequestDto;
import com.looply.market.domain.auth.login.dto.LoginResponseDto;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.micrometer.common.util.StringUtils;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.*;

@Service
public class LoginService {

    private static final Logger log = LogManager.getLogger(LoginService.class);
    private final LoginRepository loginRepository;
    private final JwtProvider jwtProvider;
    private final LoginRedisService loginRedisService;
    private final PasswordEncoder passwordEncoder;

    @Value("${jwt.refresh_expiration}")
    private long refresh_expiration;

    public LoginService(LoginRepository loginRepository, JwtProvider jwtProvider, LoginRedisService loginRedisService, PasswordEncoder passwordEncoder) {
        this.loginRepository = loginRepository;
        this.jwtProvider = jwtProvider;
        this.loginRedisService = loginRedisService;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginResponseDto login(LoginRequestDto loginRequestDto, HttpServletRequest request, HttpServletResponse response) {
        Login login = loginRepository.findByEmail(loginRequestDto.getEmail())
                .orElseThrow(() -> new RuntimeException("존재하지 않는 사용자입니다."));

        String email = login.getEmail();

        log.debug("rawPassword = {}", loginRequestDto.getPassword());
        log.debug("encodedPassword = {}", login.getPassword());

        if (!passwordEncoder.matches(loginRequestDto.getPassword(), login.getPassword())) {
            throw new RuntimeException("비밀번호가 일치하지 않습니다.");
        }

        String accessToken = jwtProvider.generateAccessToken(email);
        String refreshToken = jwtProvider.generateRefreshToken(email);
        loginRedisService.saveRefreshToken(refreshToken, email, refresh_expiration); // redis에 저장

        System.out.println("accessToken : " + accessToken);
        System.out.println("refreshToken : " + refreshToken);
        // Refresh Token을 HttpOnly 쿠키로 내려줌
        Cookie cookie = new Cookie("refreshToken", refreshToken);
        cookie.setHttpOnly(true);     // XSS 방어
        cookie.setSecure(true);       // HTTPS에서만 전송
//        cookie.setSameSite(Cookie.SameSite.STRICT); // CSRF 방어
        cookie.setPath("/");
        cookie.setMaxAge(7 * 24 * 60 * 60); // 7일
        response.addCookie(cookie);

        return new LoginResponseDto(accessToken, refreshToken);
    }

    public String reissueAccessToken(HttpServletRequest request) {
        String refreshToken = "";
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if ("refreshToken".equals(cookie.getName())) {
                    refreshToken = cookie.getValue();
                }
            }
        }
        System.out.println("refreshToken : " + refreshToken);

        if (!jwtProvider.validateToken(refreshToken)) {

            // 만료된 토큰이면 Redis에서도 삭제
            loginRedisService.deleteRefreshToken(refreshToken);
//            return ResponseEntity.status(401).body("Refresh token expired");

            throw new RuntimeException("유효하지 않은 Refresh Token");
        }

        String email = loginRedisService.getEmailByRefreshToken(refreshToken);
        System.out.println("email : " + email);
        if (email == null) {
            // Redis에 없음 = 유효하지 않은 토큰
//            return ResponseEntity.status(401).body("Invalid refresh token");
            throw new RuntimeException("유효하지 않은 Refresh Token (redis 검증 실패)");
        }
        Login login = loginRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("사용자 없음"));

//        if (!refreshToken.equals(login.getRefreshToken())) {
//            throw new RuntimeException("DB에 저장된 Refresh Token과 일치하지 않음");
//        }

        return jwtProvider.generateAccessToken(email);
    }


    /**
     * 개별 로그아웃 - 현재 토큰만 블랙리스트에 추가
     */
    public void logout(String token) {
        try {
            Claims claims = jwtProvider.parseToken(token);

            // 토큰의 만료 시간 계산
            Date expiration = claims.getExpiration();
            long currentTime = System.currentTimeMillis();
            long expirationTime = expiration.getTime();

            if (expirationTime > currentTime) {
                long ttl = (expirationTime - currentTime) / 1000; // 초 단위로 변환
                loginRedisService.saveBlacklist(token, ttl);
            }
        } catch (Exception e) {
            log.error("로그아웃 처리 중 오류 발생: {}", e.getMessage());
            throw new RuntimeException("로그아웃 처리 중 오류가 발생했습니다.");
        }
    }

    /**
     * 전체 로그아웃 - 사용자의 모든 토큰 삭제
     */
    public int logoutAll(String token) {
        try {
            Claims claims = jwtProvider.parseToken(token);
            Long userId = claims.get("email", Long.class);
            log.info("사용자 : {}", userId);

            if (userId != null) {
                // 1. 사용자의 모든 활성 토큰 조회
                Set<String> userTokens = loginRedisService.getUserTokens(userId);
                int tokenCount = userTokens != null ? userTokens.size() : 0;

                if (userTokens != null && !userTokens.isEmpty()) {
                    // 2. 각 토큰을 블랙리스트에 추가 (즉시 무효화)
                    for (Object tokenObj : userTokens) {
                        String userToken = tokenObj.toString();
                        try {
                            Claims tokenClaims = jwtProvider.parseToken(userToken);
                            Date expiration = tokenClaims.getExpiration();
                            long ttl = (expiration.getTime() - System.currentTimeMillis()) / 1000;

                            if (ttl > 0) {
                                loginRedisService.saveBlacklist(token, ttl);
                            }
                        } catch (Exception e) {
                            log.warn("개별 토큰 처리 중 오류: {}", e.getMessage());
                        }
                    }
                }

                // 3. 사용자의 활성 토큰 Set 전체 삭제
                loginRedisService.deleteUserAllToken(userId);

                log.info("사용자 {}의 모든 토큰({})이 무효화되고 삭제되었습니다.", userId, tokenCount);
                return tokenCount;
            }

            return 0;
        } catch (Exception e) {
            log.error("전체 로그아웃 처리 중 오류 발생: {}", e.getMessage());
            throw new RuntimeException("전체 로그아웃 처리 중 오류가 발생했습니다.");
        }
    }

    
    // secretKey 생성
    // 적정 교체 주기 : 6개월 ~ 1년
    public class SecretGenerator {
        public static void main(String[] args) {
            byte[] key = new byte[64]; // 512-bit key
            new SecureRandom().nextBytes(key);
            String secret = Base64.getEncoder().encodeToString(key);
            System.out.println(secret);
        }
    }

    public String getAccessToken(HttpServletRequest request) {
        // 모든 헤더 출력해서 확인
        Enumeration<String> headerNames = request.getHeaderNames();
        System.out.println("=== 요청 헤더들 ===");
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            String headerValue = request.getHeader(headerName);
            System.out.println(headerName + ": " + headerValue);
        }

        String bearerToken = request.getHeader("Authorization");
        System.out.println("Authorization 헤더: [" + bearerToken + "]");

        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            String token = bearerToken.substring(7);
            System.out.println("추출된 토큰: [" + token + "]");
            return token;
        }

        System.out.println("토큰을 찾을 수 없음");
        return null;
    }

    /**
     * 쿠키에서 JWT refresh 토큰 추출
     */
    public String getRefreshToken(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("refreshToken".equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }
        return null; // 토큰 없음
    }

    @Scheduled(fixedRate = 3600000) // 1시간마다
    public void cleanupExpiredTokens() {
        // 모든 사용자의 만료된 토큰 정리
        Set<String> userKeys = loginRedisService.getAllUserTokens();
        for (String userKey : userKeys) {
            Long email = Long.parseLong(userKey.split(":")[1]);
//            this.cleanupExpiredTokens(email);
        }
    }

    /**
     * 만료된 토큰 정리 (스케줄링으로 주기적 실행 권장)
     */
//    public void cleanupExpiredTokens(Long email) {
//        try {
//            Set<Object> tokens = redisTemplate.opsForSet().members(USER_TOKENS_PREFIX + email);
//            if (tokens == null) return;
//
//            for (Object tokenObj : tokens) {
//                try {
//                    String token = tokenObj.toString();
//                    Claims claims = parseToken(token);
//
//                    // 만료된 토큰이면 Set에서 제거
//                    if (claims.getExpiration().before(new Date())) {
//                        redisTemplate.opsForSet().remove(USER_TOKENS_PREFIX + userId, token);
//                        log.debug("만료된 토큰을 활성 목록에서 제거했습니다.");
//                    }
//                } catch (Exception e) {
//                    // 파싱 실패한 토큰도 제거
//                    redisTemplate.opsForSet().remove(USER_TOKENS_PREFIX + userId, tokenObj);
//                    log.debug("유효하지 않은 토큰을 활성 목록에서 제거했습니다.");
//                }
//            }
//        } catch (Exception e) {
//            log.error("만료된 토큰 정리 중 오류: {}", e.getMessage());
//        }
//    }
}


