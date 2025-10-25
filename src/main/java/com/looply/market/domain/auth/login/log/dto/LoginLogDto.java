package com.looply.market.domain.auth.login.log.dto;

import com.looply.market.domain.auth.login.dto.LoginRequestDto;
import com.looply.market.domain.auth.user.dto.UserRegisterRequestDto;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class LoginLogDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 개인 정보
    @Column(name = "email", unique = true, nullable = false, updatable = false)
    private String email;
    @Column(name = "password", nullable = false)
    private String password;
    // 계정 잠금
    @Column(name = "failed_login_count", insertable = false)
    private int failed_login_count;
    @Column(name = "last_failed_login_at", insertable = false)
    private String last_failed_login_at;
    @Column(name = "is_account_locked", insertable = false)
    private boolean is_account_locked;
    @Column(name = "account_locked_at", insertable = false)
    private String account_locked_at;

    public LoginLogDto(){
    }

    public LoginLogDto(Long id, String email, String password, String name, String gender, String birth_date, String mobile_number, int failed_login_count, String last_failed_login_at, boolean is_account_locked, String account_locked_at, LocalDateTime created_at, LocalDateTime updated_at, LocalDateTime deleted_at) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.failed_login_count = failed_login_count;
        this.last_failed_login_at = last_failed_login_at;
        this.is_account_locked = is_account_locked;
        this.account_locked_at = account_locked_at;
    }

    public static LoginLogDto fromRegister(UserRegisterRequestDto dto) {
        LoginLogDto entity = new LoginLogDto();
        entity.setEmail(dto.getEmail());
        entity.setPassword(dto.getPassword());
        return entity;
    }

    public void fromLogin(LoginRequestDto dto) {
        if (dto.getEmail() != null) this.password = dto.getEmail();
        if (dto.getPassword() != null) this.password = dto.getPassword();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getFailed_login_count() {
        return failed_login_count;
    }

    public void setFailed_login_count(int failed_login_count) {
        this.failed_login_count = failed_login_count;
    }

    public String getLast_failed_login_at() {
        return last_failed_login_at;
    }

    public void setLast_failed_login_at(String last_failed_login_at) {
        this.last_failed_login_at = last_failed_login_at;
    }

    public boolean isIs_account_locked() {
        return is_account_locked;
    }

    public void setIs_account_locked(boolean is_account_locked) {
        this.is_account_locked = is_account_locked;
    }

    public String getAccount_locked_at() {
        return account_locked_at;
    }

    public void setAccount_locked_at(String account_locked_at) {
        this.account_locked_at = account_locked_at;
    }

}
