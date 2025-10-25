-- 사용자
CREATE TABLE looply.users (
    id INT AUTO_INCREMENT NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(100) NOT NULL,
    gender CHAR(1) NULL,
    birth_date DATE NULL,
    mobile_number VARCHAR(20) NULL,
    failed_login_count INT DEFAULT 0,
	last_failed_login_at DATETIME NULL,
	is_account_locked BOOLEAN DEFAULT FALSE,
	account_locked_at DATETIME NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted_at DATETIME NULL,
    CONSTRAINT users_pk PRIMARY KEY (id)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4;

-- 권한
CREATE TABLE looply.roles (
    id INT AUTO_INCREMENT NOT NULL,
    name VARCHAR(50) NOT NULL, -- 예: 'admin', 'user', 'moderator'
    description TEXT,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT roles_pk PRIMARY KEY (id)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4;

-- 사용자 권한
CREATE TABLE looply.user_roles (
    user_id INT NOT NULL,
    role_id INT NOT NULL,
    assigned_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT user_roles_pk PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES looply.users(id),
    CONSTRAINT fk_role FOREIGN KEY (role_id) REFERENCES looply.roles(id)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4;

-- 로그인 기록
CREATE TABLE looply.login_logs (
    id INT AUTO_INCREMENT NOT NULL,
    user_id INT NOT NULL,
    login_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    ip_address VARCHAR(45), -- IPv6까지 고려
    user_agent TEXT, -- 브라우저 정보
    success TINYINT(1) NOT NULL DEFAULT 1, -- 로그인 성공 여부
    CONSTRAINT login_logs_pk PRIMARY KEY (id),
    CONSTRAINT fk_login_user FOREIGN KEY (user_id) REFERENCES looply.users(id)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4;

-- 유저 토큰 관리 (JWT)
CREATE TABLE looply.user_tokens (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    access_token TEXT NOT NULL,
    refresh_token TEXT,
    device_info VARCHAR(255), -- 예: 'iPhone 14 / Safari'
    ip_address VARCHAR(45),
    issued_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    expires_at DATETIME NOT NULL,
    last_used_at DATETIME,
    is_revoked BOOLEAN DEFAULT FALSE,
    CONSTRAINT fk_token_user FOREIGN KEY (user_id) REFERENCES looply.users(id)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4;


-- 소셜 로그인 (OAuth)
CREATE TABLE looply.social_accounts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    provider VARCHAR(20) NOT NULL, -- 'kakao', 'naver', 'google'
    provider_user_id VARCHAR(100) NOT NULL, -- 소셜 플랫폼의 사용자 ID
    email VARCHAR(255), -- 소셜에서 제공된 이메일
nickname VARCHAR(100),
    profile_image_url TEXT,
    linked_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_social_user FOREIGN KEY (user_id) REFERENCES looply.users(id)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4;

