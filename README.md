# Spring Boot Backend Project

Spring Boot 기반의 RESTful API 백엔드 프로젝트입니다. 상품 관리, 게시판, 회원 관리 기능을 제공하며, Redis 캐싱을 통한 성능 최적화와 JWT 기반 인증을 구현했습니다.

## 📋 목차
- [프로젝트 소개](#프로젝트-소개)
- [주요 기능](#주요-기능)
- [기술 스택](#기술-스택)
- [성능 테스트](#성능-테스트)
- [시작하기](#시작하기)
- [API 문서](#api-문서)
- [프로젝트 구조](#프로젝트-구조)

## 🚀 프로젝트 소개

이 프로젝트는 실무 환경을 고려한 백엔드 API 서버로, 다음과 같은 핵심 목표를 가지고 개발되었습니다.
- Redis 캐싱을 통한 대용량 트래픽 처리 성능 개선
- JWT 기반의 안전한 인증/인가 시스템 구현
- RESTful API 설계 원칙 준수
- 100만 건 이상의 데이터 처리 성능 검증

## ✨ 주요 기능

### 1. 상품 관리 (Product)
- CRUD 기능 제공
- Spring Data JPA를 활용한 데이터베이스 연동

### 2. 게시판 (Board)
- 게시글 CRUD 기능
- **Redis 캐싱 적용**으로 조회 성능 최적화
- 100만 건 이상의 데이터로 성능 테스트 완료 (k6 도구 활용)
- 캐싱 적용 전후 성능 비교 분석

### 3. 회원 관리 (Member)
- 회원가입 및 로그인 기능
- **JWT 기반 인증** (Access Token / Refresh Token)
- Refresh Token은 Redis에 저장하여 관리
- Spring Security를 활용한 보안 강화
- OAuth 2.0 소셜 로그인 (개발 진행 중)

## 🛠 기술 스택

### Core
![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.3-6DB33F?style=flat&logo=spring-boot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-6DB33F?style=flat&logo=spring-security&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?style=flat&logo=json-web-tokens&logoColor=white)

### Database & Cache
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat&logo=mysql&logoColor=white)
![Redis](https://img.shields.io/badge/Redis-DC382D?style=flat&logo=redis&logoColor=white)
![JPA](https://img.shields.io/badge/Spring%20Data%20JPA-6DB33F?style=flat&logo=spring&logoColor=white)

### Tools
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=flat&logo=gradle&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=flat&logo=swagger&logoColor=white)
![k6](https://img.shields.io/badge/k6-7D64FF?style=flat&logo=k6&logoColor=white)

**상세 기술 스택**
- Java 17
- Spring Boot 3.5.3
- Spring Data JPA (ORM)
- Spring Security (인증/인가)
- MySQL (데이터베이스)
- Redis (캐시 & Refresh Token 저장소)
- JWT (jjwt 0.11.5)
- Swagger/OpenAPI 3.0 (API 문서화)
- Lombok (코드 간소화)
- P6Spy (SQL 쿼리 로깅)
- Gradle (빌드 도구)
- k6 (성능 테스트)

## 📊 성능 테스트

### 테스트 환경
- **테스트 도구**: k6
- **데이터 규모**: 100만 건 이상
- **테스트 대상**: 게시판 조회 API

### Redis 캐싱 성능 개선 결과
Redis 캐싱을 적용한 게시판 조회 성능 테스트 결과:

| 구분 | 평균 응답 시간 | 처리량 (TPS) | 개선율 |
|------|--------------|-------------|--------|
| **캐싱 미적용** | 17초 | 4.69 req/s | - |
| **Redis 캐싱** | 1.09초 | 86.38 req/s | **1,741%** ⬆️ |

> 💡 상세한 테스트 시나리오 및 결과는 `/docs/performance-test.md` 참조

## 📦 시작하기

### 필수 요구사항
- Java 17 이상
- Gradle 7.x 이상
- MySQL 8.0
- Redis 6.0 이상

### 설치 및 실행

1. **저장소 클론**
```bash
git clone https://github.com/your-username/project-name.git
cd project-name
```

2. **데이터베이스 설정**
   MySQL과 Redis를 실행하고 데이터베이스를 생성합니다.
```sql
CREATE DATABASE mydb;
```

### 환경 설정

1. **application.yml 파일 생성**
```bash
# application.yml.example을 복사
cp src/main/resources/application.yml.example src/main/resources/application.yml
```

2. **application.yml 파일 수정**
   - 데이터베이스 정보 입력 (username, password, database name)
   - JWT Secret Key 설정 (최소 256bit 이상)
   - Redis 호스트/포트 확인

3. **필수 입력 항목**
```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/looply  # 실제 DB명
       username: root                            # 실제 사용자명
       password: your_password                   # 실제 비밀번호
   
   jwt:
     secret: your-very-long-secret-key-here     # 실제 Secret Key
```

4. **애플리케이션 빌드 및 실행**
```bash
# Gradle 빌드
./gradlew clean build

# 애플리케이션 실행
./gradlew bootRun
```

5. **정상 동작 확인**
```bash
# 헬스 체크
curl http://localhost:8080/actuator/health
```

## 📝 API 문서

애플리케이션 실행 후 Swagger UI에서 API 문서를 확인할 수 있습니다.

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

### 주요 API 엔드포인트

#### 상품 (Item)
- `GET /api/items` - 상품 목록 조회
- `GET /api/items/{id}` - 상품 상세 조회
- `POST /api/items` - 상품 등록
- `PUT /api/items/` - 상품 수정
- `DELETE /api/items/` - 상품 삭제

#### 게시판 (Board)
- `GET /api/boards` - 게시글 목록 조회 (Redis 캐싱 적용)
- `GET /api/boards/{id}` - 게시글 상세 조회
- `POST /api/boards` - 게시글 작성
- `PUT /api/boards/{id}` - 게시글 수정
- `DELETE /api/boards/{id}` - 게시글 삭제

#### 회원 (User)
- `POST /api/auth/users` - 회원가입
- `POST /api/auth/users/{id}` - 회원 상세 조회
- `POST /api/auth/users` - 게시글 작성
- `PUT /api/auth/users/{id}` - 게시글 수정
- `DELETE /api/items/` - 상품 삭제
- `POST /api/auth/login` - 로그인 (JWT 발급)
- `POST /api/auth/refresh` - Access Token 재발급
- `POST /api/auth/logout` - 로그아웃
- `GET /api/members/me` - 내 정보 조회

## 📁 프로젝트 구조
```
src/
├── main/
│   ├── java/
│   │   └── com/looply/market/
│   │       ├── LooplyApplication.java          # 메인 애플리케이션
│   │       ├── config/                         # 설정 클래스
│   │       │   ├── SwaggerConfig.java
│   │       │   ├── jwt/
│   │       │   │   ├── JwtAuthenticationFilter.java
│   │       │   │   └── JwtProvider.java
│   │       │   ├── redis/
│   │       │   │   ├── RedisCacheConfig.java
│   │       │   │   └── RedisConfig.java
│   │       │   └── security/
│   │       │       └── SecurityConfig.java
│   │       ├── domain/                         # 도메인 계층
│   │       │   ├── auth/                       # 인증/인가
│   │       │   │   ├── login/
│   │       │   │   │   ├── LoginController.java
│   │       │   │   │   ├── LoginService.java
│   │       │   │   │   ├── LoginRedisService.java
│   │       │   │   │   ├── LoginRepository.java
│   │       │   │   │   ├── dto/
│   │       │   │   │   └── log/
│   │       │   │   │       ├── LoginLog.java
│   │       │   │   │       └── LoginLogRepository.java
│   │       │   │   └── user/                   # 회원 관리
│   │       │   │       ├── User.java
│   │       │   │       ├── UserController.java
│   │       │   │       ├── UserService.java
│   │       │   │       ├── UserRepository.java
│   │       │   │       └── dto/
│   │       │   ├── board/                      # 게시판
│   │       │   │   ├── Board.java
│   │       │   │   ├── BoardController.java
│   │       │   │   ├── BoardService.java
│   │       │   │   └── BoardRepository.java
│   │       │   └── item/                       # 상품
│   │       │       ├── Item.java
│   │       │       ├── ItemController.java
│   │       │       ├── ItemService.java
│   │       │       ├── ItemRepository.java
│   │       │       └── dto/
│   │       └── oauth/                          # OAuth 2.0 (개발 중)
│   │           ├── dto/
│   │           ├── handler/
│   │           ├── provider/
│   │           ├── service/
│   │           └── util/
│   └── resources/
│       ├── application.yml                     # 메인 설정
│       ├── application-oauth.yml               # OAuth 설정
│       └── templates/
│           └── k6_script.js                    # 성능 테스트 스크립트
└── test/
    └── java/
        └── com/looply/market/
            └── LooplyApplicationTests.java

docs/
└── performance-test.md                         # 성능 테스트 결과

sql/
├── item.sql                                    # 상품 테이블 스키마
└── users.sql                                   # 회원 테이블 스키마
```

### 주요 디렉토리 설명

#### `/config`
- **jwt**: JWT 토큰 생성/검증 로직
- **redis**: Redis 연결 및 캐시 설정
- **security**: Spring Security 설정

#### `/domain`
- **auth/login**: 로그인/로그아웃, JWT 발급
- **auth/user**: 회원가입, 회원 정보 관리
- **board**: 게시판 CRUD (Redis 캐싱 적용)
- **item**: 상품 CRUD

#### `/oauth`
- OAuth 2.0 소셜 로그인 (Google) - 개발 진행 중
- 
```

## 🔐 인증 플로우

### JWT 기반 인증 프로세스

1. **로그인**
    - 사용자가 이메일/비밀번호로 로그인
    - 서버는 Access Token (1시간)과 Refresh Token (7일) 발급
    - Refresh Token은 Redis에 저장

2. **API 요청**
    - 클라이언트는 Authorization 헤더에 Access Token 포함
    - `Authorization: Bearer {access_token}`

3. **토큰 갱신**
    - Access Token 만료 시 Refresh Token으로 재발급
    - Redis에서 Refresh Token 유효성 검증

4. **로그아웃**
    - Redis에서 Refresh Token 삭제

## 🚧 개발 진행 상황

- ✅ 상품 관리 CRUD
- ✅ 게시판 CRUD + Redis 캐싱
- ✅ 회원가입/로그인
- ✅ JWT 인증 (Access/Refresh Token)
- ✅ Redis 기반 Refresh Token 관리
- ✅ k6 성능 테스트
- 🚧 OAuth 2.0 소셜 로그인 (개발 중)

## 📈 향후 계획

- OAuth 2.0 소셜 로그인 완성 (Google, Kakao, Naver)
- 이메일 인증 기능 추가
- 게시판 댓글 기능 구현
- 파일 업로드/다운로드 기능
- API Rate Limiting 적용
- Docker 컨테이너화

## 🤝 기여하기

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 라이선스

이 프로젝트는 MIT 라이선스 하에 배포됩니다. 자세한 내용은 `LICENSE` 파일을 참조하세요.

## 📧 연락처

프로젝트에 대한 문의사항이 있으시면 이슈를 등록해주세요.
- mail : pkt1995@naver.com

---

⭐ 이 프로젝트가 도움이 되었다면 Star를 눌러주세요!