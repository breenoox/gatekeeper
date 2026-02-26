package com.github.breenoox.gatekeeper_spring_boot_starter.key;

import org.aspectj.lang.ProceedingJoinPoint;

public interface RateLimitKeyResolver {
    String resolve(String clientId, ProceedingJoinPoint joinPoint);
}
