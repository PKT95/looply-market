/*
package com.looply.market.oauth.handler;

import com.example.oauth.auth.jwt.JwtTokenDto;
import com.looply.market.config.jwt.JwtProvider;
import com.example.oauth.auth.service.TokenService;
import com.looply.market.oauth.service.CustomOAuth2User;
import com.looply.market.oauth.util.CookieUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtProvider jwtProvider;
    private final TokenService tokenService;

    @Value("${app.oauth2.redirect-uri:http://localhost:3000/oauth/callback}")
    private String redirectUri;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {

        CustomOAuth2User oAuth2User = (CustomOAuth2User) authentication.getPrincipal();

        log.info("OAuth2 Login Success - User: {}, Email: {}",
                oAuth2User.getUserId(), oAuth2User.getEmail());

        // JWT 토큰 생성
        JwtTokenDto tokenDto = jwtProvider.generateToken(
                oAuth2User.getUserId(),
                oAuth2User.getEmail(),
                oAuth2User.getAuthorities()
        );

        // Refresh Token을 Redis에 저장
        tokenService.saveRefreshToken(
                oAuth2User.getUserId(),
                tokenDto.getRefreshToken()
        );

        // 쿠키에 토큰 저장 (옵션)
        CookieUtil.addCookie(response, "accessToken", tokenDto.getAccessToken(), 900); // 15분
        CookieUtil.addCookie(response, "refreshToken", tokenDto.getRefreshToken(), 604800); // 7일

        // 프론트엔드로 리다이렉트 (쿼리 파라미터로 토큰 전달)
        String targetUrl = UriComponentsBuilder.fromUriString(redirectUri)
                .queryParam("accessToken", tokenDto.getAccessToken())
                .queryParam("refreshToken", tokenDto.getRefreshToken())
                .build()
                .toUriString();

        log.info("Redirecting to: {}", targetUrl);
        getRedirectStrategy().sendRedirect(request, response, targetUrl);
    }
}
*/
