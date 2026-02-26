package com.github.breenoox.gatekeeper_spring_boot_starter.key;

import com.github.breenoox.gatekeeper_spring_boot_starter.config.GatekeeperRateLimitProperties;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.springframework.util.StringUtils;

@RequiredArgsConstructor
public class DefaultRateLimitKeyResolver implements RateLimitKeyResolver{

    private final GatekeeperRateLimitProperties properties;

    @Override
    public String resolve(String clientId, ProceedingJoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();

        String prefix = properties.getKeyPrefix();
        if (!StringUtils.hasText(prefix)) {
            prefix = "rate_limit";
        }

        return prefix + clientId + ":" + methodName;
    }
}
