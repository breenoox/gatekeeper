package com.github.breenoox.gatekeeper_spring_boot_starter.limiter;

public interface RateLimiter {
    boolean isAllowed(String key, long limit, long durationSeconds);
}
