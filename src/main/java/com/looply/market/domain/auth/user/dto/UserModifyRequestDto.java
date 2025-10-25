package com.looply.market.domain.auth.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UserModifyRequestDto {

    private Long id;

    // 개인 정보
    @NotBlank(message = "비밀번호는 필수입니다.")
    private String password;

    @NotBlank(message = "이름은 필수입니다.")
    private String name;
    private String gender;

    @Pattern(regexp = "^\\d{4}\\d{2}\\d{2}$", message = "생년월일은 YYYYMMDD 형식이어야 합니다")
    private String birth_date;
    private String mobile_number;

    public UserModifyRequestDto(Long id, String email, String password, String name, String gender, String birth_date, String mobile_number) {
        this.id = id;
        this.password = password;
        this.name = name;
        this.gender = gender;
        this.birth_date = birth_date;
        this.mobile_number = mobile_number;
    }

    public Long getId() {
        return id;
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
}
