package com.looply.market.domain.auth.login.dto;

import com.looply.market.domain.auth.login.Login;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LogoutResponseDto {
    private String message;
    private String logoutType; // "individual" or "all"
    private int deletedTokenCount;
    private String timestamp;

    public static LogoutResponseDto individual(String message) {
        return LogoutResponseDto.builder()
                .message(message)
                .logoutType("individual")
                .deletedTokenCount(1)
                .timestamp(String.valueOf(System.currentTimeMillis()))
                .build();
    }

    public static LogoutResponseDto all(String message, int deletedCount) {
        return LogoutResponseDto.builder()
                .message(message)
                .logoutType("all")
                .deletedTokenCount(deletedCount)
                .timestamp(String.valueOf(System.currentTimeMillis()))
                .build();
    }
}
