package com.looply.market.domain.auth.login;

import com.looply.market.domain.auth.login.dto.LoginRequestDto;
import com.looply.market.domain.auth.login.dto.LoginResponseDto;
import com.looply.market.domain.auth.login.dto.LogoutResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public LoginResponse<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto,
                                                 HttpServletRequest request,
                                                 HttpServletResponse response) {
        return LoginResponse.ok(loginService.login(loginRequestDto, request, response));
    }

    @PostMapping("/refresh")
    public LoginResponse<Map<String, String>> refresh(HttpServletRequest request) {
        String newAccessToken = loginService.reissueAccessToken(request);
        Map<String, String> token = new HashMap<>();
        token.put("accessToken", newAccessToken);
        return LoginResponse.ok(token);
    }
    /**
     * 개별 로그아웃 API
     * 현재 사용 중인 토큰만 무효화
     */
    @PostMapping("/logout")
    public LogoutResponse<LogoutResponseDto> logout(HttpServletRequest request) {
        String token = extractTokenFromRequest(request);
        loginService.logout(token);

        LogoutResponseDto responseDto = LogoutResponseDto.builder()
                .message("성공적으로 로그아웃되었습니다.")
                .logoutType("individual")
                .deletedTokenCount(1)
                .build();

        return LogoutResponse.ok(responseDto);
    }

    /**
     * 전체 로그아웃 API
     * 모든 디바이스에서 로그아웃 - 기존 토큰들 실제 삭제
     */
    @PostMapping("/logout-all")
    public LogoutResponse<LogoutResponseDto> logoutAll(HttpServletRequest request) {
        String token = extractTokenFromRequest(request);
        int deletedTokens = loginService.logoutAll(token);

        LogoutResponseDto responseDto = LogoutResponseDto.builder()
                .message(String.format("모든 디바이스에서 로그아웃되었습니다. (삭제된 토큰: %d개)", deletedTokens))
                .logoutType("all")
                .deletedTokenCount(deletedTokens)
                .build();

        return LogoutResponse.ok(responseDto);
    }

    /**
     * 사용자의 활성 세션 조회
     */
    /*@GetMapping("/sessions")
    public LoginResponse<SessionCountDto> getActiveSessions(HttpServletRequest request) {
        String token = extractTokenFromRequest(request);
        int sessionCount = loginService.getActiveSessionCount(token);

        SessionCountDto responseDto = SessionCountDto.builder()
                .activeSessionCount(sessionCount)
                .message("활성 세션 수를 조회했습니다.")
                .build();

        return LoginResponse.ok(responseDto);
    }*/

    /**
     * HTTP 요청에서 JWT 토큰 추출
     */
    private String extractTokenFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        throw new IllegalArgumentException("토큰이 없습니다.");
    }
}
