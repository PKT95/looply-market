package com.looply.market.domain.auth.user;

import com.looply.market.domain.auth.user.dto.UserModifyRequestDto;
import com.looply.market.domain.auth.user.dto.UserRegisterRequestDto;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.LastModifiedDate;

import javax.management.relation.Role;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // DB에 AUTO_INCREMENT 설정이 없으면 insert 에러 발생.
    private Long id;

    // 개인 정보
    @Column(name = "email", unique = true, nullable = false, updatable = false)
    private String email;
    @Column(name = "password", nullable = false)
    private String password;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "gender", nullable = true)
    private String gender;
    @Column(name = "birth_date", nullable = true)
    private String birth_date;
    @Column(name = "mobile_number", nullable = true)
    private String mobile_number;

    // 계정 잠금
    @Column(name = "failed_login_count", insertable = false, nullable = true)
    private int failed_login_count;
    @Column(name = "last_failed_login_at", insertable = false, nullable = true)
    private LocalDateTime last_failed_login_at;
    @Column(name = "is_account_locked", insertable = false)
    private Boolean is_account_locked;
    @Column(name = "account_locked_at", insertable = false, nullable = true)
    private LocalDateTime account_locked_at;

    // 일자
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime created_at;
    @LastModifiedDate
    @Column(name = "updated_at", insertable = false, nullable = true)
    private LocalDateTime updated_at;
    @Column(name = "deleted_at", insertable = false, nullable = true)
    private LocalDateTime deleted_at;

    // OAuth 관련 필드 추가
    private String provider;  // google, kakao, naver
    private String providerId;  // OAuth provider의 사용자 ID
    private Role role;

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getProviderId() {
        return providerId;
    }

    public void setProviderId(String providerId) {
        this.providerId = providerId;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public User(){
    }

    public User(Long id, String email, String password, String name, String gender, String birth_date, String mobile_number, int failed_login_count, LocalDateTime last_failed_login_at, Boolean is_account_locked, LocalDateTime account_locked_at, LocalDateTime created_at, LocalDateTime updated_at, LocalDateTime deleted_at) {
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

    public static User fromRegister(UserRegisterRequestDto dto) {
        User entity = new User();
        entity.setEmail(dto.getEmail());
        entity.setPassword(dto.getPassword());
        entity.setName(dto.getName());
        entity.setGender(dto.getGender());
        entity.setBirth_date(dto.getBirth_date());
        entity.setMobile_number(dto.getMobile_number());
        return entity;
    }

    public void fromModify(UserModifyRequestDto dto) {
        if (dto.getPassword() != null) this.password = dto.getPassword();
        if (dto.getName() != null) this.name = dto.getName();
        if (dto.getGender() != null) this.gender = dto.getGender();
        if (dto.getBirth_date() != null) this.birth_date = dto.getBirth_date();
        if (dto.getMobile_number() != null) this.mobile_number = dto.getMobile_number();
    }

    public void fromSoftDelete() {
        this.deleted_at = LocalDateTime.now();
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBirth_date() {
        return birth_date;
    }

    public void setBirth_date(String birth_date) {
        this.birth_date = birth_date;
    }

    public String getMobile_number() {
        return mobile_number;
    }

    public void setMobile_number(String mobile_number) {
        this.mobile_number = mobile_number;
    }

    public int getFailed_login_count() {
        return failed_login_count;
    }

    public void setFailed_login_count(int failed_login_count) {
        this.failed_login_count = failed_login_count;
    }

    public LocalDateTime getLast_failed_login_at() {
        return last_failed_login_at;
    }

    public void setLast_failed_login_at(LocalDateTime last_failed_login_at) {
        this.last_failed_login_at = last_failed_login_at;
    }

    public Boolean isIs_account_locked() {
        return is_account_locked;
    }

    public void setIs_account_locked(Boolean is_account_locked) {
        this.is_account_locked = is_account_locked;
    }

    public LocalDateTime getAccount_locked_at() {
        return account_locked_at;
    }

    public void setAccount_locked_at(LocalDateTime account_locked_at) {
        this.account_locked_at = account_locked_at;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    public LocalDateTime getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(LocalDateTime updated_at) {
        this.updated_at = updated_at;
    }

    public LocalDateTime getDeleted_at() {
        return deleted_at;
    }

    public void setDeleted_at(LocalDateTime deleted_at) {
        this.deleted_at = deleted_at;
    }

    public Boolean isDeleted() {
        return this.deleted_at != null;
    }
}
