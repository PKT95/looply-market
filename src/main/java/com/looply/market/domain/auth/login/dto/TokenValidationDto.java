package com.looply.market.domain.auth.login.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TokenValidationDto {
    private boolean valid;
    private String message;
    private Long userId;
    private String email;
    private String role;
    private String timestamp;

    public static TokenValidationDto valid(String message, Long userId, String email, String role) {
        return TokenValidationDto.builder()
                .valid(true)
                .message(message)
                .userId(userId)
                .email(email)
                .role(role)
                .timestamp(String.valueOf(System.currentTimeMillis()))
                .build();
    }

    public static TokenValidationDto invalid(String message) {
        return TokenValidationDto.builder()
                .valid(false)
                .message(message)
                .userId(null)
                .email(null)
                .role(null)
                .timestamp(String.valueOf(System.currentTimeMillis()))
                .build();
    }
}