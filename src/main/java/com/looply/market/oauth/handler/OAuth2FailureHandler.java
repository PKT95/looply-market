package com.looply.market.oauth.handler;

import com.looply.market.oauth.util.CookieUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;

@Slf4j
@Component
public class OAuth2FailureHandler extends SimpleUrlAuthenticationFailureHandler {

    @Value("${app.oauth2.failure-redirect-uri:http://localhost:3000/login?error=true}")
    private String failureRedirectUri;

    @Override
    public void onAuthenticationFailure(HttpServletRequest request,
                                        HttpServletResponse response,
                                        AuthenticationException exception) throws IOException {

        log.error("OAuth2 Login Failed: {}", exception.getMessage());

        String targetUrl = UriComponentsBuilder.fromUriString(failureRedirectUri)
                .queryParam("error", exception.getLocalizedMessage())
                .build()
                .toUriString();

        CookieUtil.deleteCookie(request, response, "accessToken");
        CookieUtil.deleteCookie(request, response, "refreshToken");

        getRedirectStrategy().sendRedirect(request, response, targetUrl);
    }
}
