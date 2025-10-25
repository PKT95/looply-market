package com.looply.market.domain.auth.login.dto;

import com.looply.market.domain.auth.login.Login;

public class LoginResponseDto {
    private String accessToken;
    private String refreshToken; // 일반적으로는 HttpOnly Cookie로 내려줌
    private String tokenType = "Bearer";

    public LoginResponseDto(String accessToken, String refreshToken) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }

    // Entity → DTO 변환 메서드
    public static LoginResponseDto fromEntity(Login login) {
        return new LoginResponseDto(
                login.getEmail(),
                login.getPassword()
        );
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public String getTokenType() {
        return tokenType;
    }
}
