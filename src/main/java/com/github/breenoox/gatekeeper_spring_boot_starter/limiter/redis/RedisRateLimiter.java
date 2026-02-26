package com.github.breenoox.gatekeeper_spring_boot_starter.limiter.redis;

import com.github.breenoox.gatekeeper_spring_boot_starter.limiter.RateLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.RedisScript;

import static java.util.Collections.singletonList;

@RequiredArgsConstructor
public class RedisRateLimiter implements RateLimiter {

    private final RedisTemplate<String, Object> redisTemplate;
    private final RedisScript<Long> rateLimitScript;

    @Override
    public boolean isAllowed(String key, long limit, long durationSeconds) {
        Long result = redisTemplate.execute(
                rateLimitScript,
                singletonList(key),
                limit,
                durationSeconds
        );

        if (result == null) {
            return true;
        }

        return result == 1L;
    }
}
