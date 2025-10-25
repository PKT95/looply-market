package com.looply.market.domain.auth.user.dto;

import com.looply.market.domain.auth.user.User;

import java.time.LocalDateTime;

public class UserResponseDto {
    private Long id;

    // 개인 정보
    private String email;
    private String password;
    private String name;
    private String gender;
    private String birth_date;
    private String mobile_number;

    // 계정 잠금
    private int failed_login_count;
    private LocalDateTime last_failed_login_at;
    private Boolean is_account_locked = false;
    private LocalDateTime account_locked_at;

    // 일자
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
    private LocalDateTime deleted_at;

    public UserResponseDto(Long id, String email, String password, String name, String gender, String birth_date, String mobile_number, int failed_login_count, LocalDateTime last_failed_login_at, Boolean is_account_locked, LocalDateTime account_locked_at, LocalDateTime created_at, LocalDateTime updated_at, LocalDateTime deleted_at) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.name = name;
        this.gender = gender;
        this.birth_date = birth_date;
        this.mobile_number = mobile_number;
        this.failed_login_count = failed_login_count;
        this.last_failed_login_at = last_failed_login_at;
        this.is_account_locked = is_account_locked;
        this.account_locked_at = account_locked_at;
        this.created_at = created_at;
        this.updated_at = updated_at;
        this.deleted_at = deleted_at;
    }

    // Entity → DTO 변환 메서드
    public static UserResponseDto fromEntity(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getEmail(),
                user.getPassword(),
                user.getName(),
                user.getGender(),
                user.getBirth_date(),
                user.getMobile_number(),
                user.getFailed_login_count(),
                user.getLast_failed_login_at(),
                user.isIs_account_locked(),
                user.getAccount_locked_at(),
                user.getCreated_at(),
                user.getUpdated_at(),
                user.getDeleted_at()
        );
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getBirth_date() {
        return birth_date;
    }

    public String getMobile_number() {
        return mobile_number;
    }

    public int getFailed_login_count() {
        return failed_login_count;
    }

    public LocalDateTime getLast_failed_login_at() {
        return last_failed_login_at;
    }

    public Boolean isIs_account_locked() {
        return is_account_locked;
    }

    public LocalDateTime getAccount_locked_at() {
        return account_locked_at;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public LocalDateTime getUpdated_at() {
        return updated_at;
    }

    public LocalDateTime getDeleted_at() {
        return deleted_at;
    }
}
