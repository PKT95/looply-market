package com.looply.market.domain.auth.login.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SessionCountDto {
    private int activeSessionCount;
    private String message;
    private String timestamp;

    public static SessionCountDto of(int sessionCount, String message) {
        return SessionCountDto.builder()
                .activeSessionCount(sessionCount)
                .message(message)
                .timestamp(String.valueOf(System.currentTimeMillis()))
                .build();
    }
}