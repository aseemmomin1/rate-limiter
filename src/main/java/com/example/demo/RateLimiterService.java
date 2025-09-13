package com.example.demo;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RateLimiterService {

    private final RedisTemplate<String, String> redisTemplate;

    public RateLimiterService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean isAllowed(String userId) {
        String key = "rate_limit:" + userId;
        ValueOperations<String, String> ops = redisTemplate.opsForValue();
        Long count = ops.increment(key);

        if (count == 1) {
            redisTemplate.expire(key, Duration.ofSeconds(60)); // 60s window
        }

        return count <= 5; // Max 5 requests/minute
    }
}
