package com.looply.market.domain.auth.login;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Service
public class LoginRedisService {

    private final RedisTemplate<String, String> redisTemplate;
    private static final String USER_TOKENS_PREFIX = "user_tokens:email:";
    private static final String BLACKLIST_PREFIX = "blacklist:";
    private static final String USER_LOGOUT_PREFIX = "user_logout:";

    public LoginRedisService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void saveRefreshToken(String refreshToken, String email, long ttlMillis) {
        long ttlSeconds = ttlMillis / 1000;
        redisTemplate.opsForValue().set(USER_TOKENS_PREFIX + refreshToken, email, ttlSeconds, TimeUnit.SECONDS);
    }

    public String getRefreshTokenByEmail(String email) {
        return redisTemplate.opsForValue().get("refreshToken:" + email);
    }

    public Set<String> getAllUserTokens() {
        return redisTemplate.keys("user_tokens:email:*");
    }

    public Set<String> getUserTokens(Long userId) {
        return redisTemplate.opsForSet().members(USER_TOKENS_PREFIX + userId);
    }

    public String getEmailByRefreshToken(String refreshToken) {
        return redisTemplate.opsForValue().get(USER_TOKENS_PREFIX + refreshToken);
    }

    public void deleteRefreshToken(String refreshToken) {
        redisTemplate.delete(refreshToken);
    }

    public void deleteUserAllToken(Long userId) {
        redisTemplate.delete(USER_TOKENS_PREFIX + userId);
    }

    public void saveBlacklist(String token, long ttl) {
        // Redis에 토큰을 블랙리스트로 등록
        String blacklistKey = BLACKLIST_PREFIX + token;
        redisTemplate.opsForValue().set(blacklistKey, "true", Duration.ofSeconds(ttl));

        System.out.println("토큰이 블랙리스트에 추가되었습니다. TTL: {} 초 : " +  ttl);
    }

}

