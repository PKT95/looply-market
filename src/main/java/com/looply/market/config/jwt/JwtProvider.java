package com.looply.market.config.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Map;

@Component
public class JwtProvider {

    @Value("${jwt.secret}")
    private String secretKey;
    private Key key;

    @PostConstruct // Spring이 빈을 생성하고 값(@Value)이 주입된 이후에 실행됨
    public void init() {
        this.key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    public Key getKey() {
        return key;
    }

//    @Value("${jwt.expiration}")
//    private long expiration;

    @Value("${jwt.access_expiration}")
    private long access_expiration;
    @Value("${jwt.refresh_expiration}")
    private long refresh_expiration;

    // 공용 메서드
    private String generateToken(String email, long expiration) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role", "USER")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // Access / Refresh 토큰 생성
    public String generateAccessToken(String email) {
        return generateToken(email, access_expiration);
    }

    public String generateRefreshToken(String email) {
        return generateToken(email, refresh_expiration);
    }

    public boolean validateToken(String token) {
        System.out.println("<validateToken>");
        try {
            Jwts.parserBuilder()
                    .setSigningKey(this.getKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (io.jsonwebtoken.security.SecurityException | MalformedJwtException e) {
            System.out.println("잘못된 JWT 서명입니다.");
        } catch (ExpiredJwtException e) {
            System.out.println("만료된 JWT 토큰입니다.");
        } catch (UnsupportedJwtException e) {
            System.out.println("지원되지 않는 JWT 토큰입니다.");
        } catch (IllegalArgumentException e) {
            System.out.println("JWT claims가 비어있습니다.");
        }
        return false;
    }

    public String getEmailFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(this.getKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    /**
     * JWT 토큰 파싱
     */
    public Claims parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(this.getKey())
                .parseClaimsJws(token)
                .getBody();
    }
}
