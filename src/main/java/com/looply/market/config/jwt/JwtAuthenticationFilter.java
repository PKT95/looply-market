package com.looply.market.config.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtProvider jwtProvider;

    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer";

    public JwtAuthenticationFilter(JwtProvider jwtProvider) {
        this.jwtProvider = jwtProvider;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        try {
            // JWT 토큰을 요청에서 추출
            String token = extractTokenFromRequest(request);

            // 토큰이 유효한지 검증
            if (StringUtils.hasText(token) && jwtProvider.validateToken(token)) {
                // 토큰에서 사용자 정보 추출
                String email = jwtProvider.getEmailFromToken(token);

                System.out.println("Valid JWT token found for user: " +  email);

                // Spring Security 인증 객체 생성
                Authentication authentication = createAuthentication(email, request);

                // SecurityContext에 인증 정보 설정
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }

        } catch (Exception e) {
            System.out.println("JWT 인증 처리 중 오류 발생: " + e);
            // 인증 실패시 SecurityContext 초기화
            SecurityContextHolder.clearContext();

            // 응답에 에러 정보 설정 (선택적)
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write("{\"error\": \"Invalid JWT token\"}");
            return;
        }

        // 다음 필터로 요청 전달
        filterChain.doFilter(request, response);
    }

    /**
     * 요청에서 JWT 토큰을 추출하는 메서드
     */
    private String extractTokenFromRequest(HttpServletRequest request) {
        // Authorization 헤더에서 토큰 추출
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);

        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith(BEARER_PREFIX)) {
            return bearerToken.substring(BEARER_PREFIX.length());
        }

        return null;
    }

    /**
     * Spring Security 인증 객체 생성
     */
    private Authentication createAuthentication(String email, HttpServletRequest request) {
        // 기본 권한 설정 (필요에 따라 DB에서 사용자 권한 조회 가능)
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_USER");

        // 인증 토큰 생성
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(
                        email,                                    // principal (사용자 식별자)
                        null,                                    // credentials (비밀번호, JWT에서는 null)
                        Collections.singletonList(authority)     // authorities (권한 목록)
                );

        // 요청 세부 정보 설정 (IP 주소, 세션 ID 등)
        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

        return authToken;
    }

    /**
     * 특정 요청에 대해 필터를 적용하지 않을 경우 사용
     * (현재는 모든 요청에 적용)
     */
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();

        // 인증이 필요 없는 경로들은 필터를 거치지 않음
        return path.startsWith("/auth/") ||
                path.startsWith("/public/") ||
                path.startsWith("/h2-console/") ||
                path.startsWith("/swagger-ui/") ||
                path.startsWith("/v3/api-docs/") ||
                path.equals("/actuator/health");
    }
}