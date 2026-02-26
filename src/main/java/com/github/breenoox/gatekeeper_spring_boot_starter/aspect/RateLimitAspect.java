package com.github.breenoox.gatekeeper_spring_boot_starter.aspect;

import com.github.breenoox.gatekeeper_spring_boot_starter.annotation.RateLimit;
import com.github.breenoox.gatekeeper_spring_boot_starter.exception.RateLimitExceededException;
import com.github.breenoox.gatekeeper_spring_boot_starter.key.RateLimitKeyResolver;
import com.github.breenoox.gatekeeper_spring_boot_starter.limiter.RateLimiter;
import com.github.breenoox.gatekeeper_spring_boot_starter.web.ClientIdentifierResolver;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Slf4j
@RequiredArgsConstructor
public class RateLimitAspect {

    private final RateLimiter rateLimiter;
    private final ClientIdentifierResolver clientIdentifierResolver;
    private final RateLimitKeyResolver rateLimitKeyResolver;

    @Around("@annotation(rateLimit)")
    public Object enforceRateLimit(ProceedingJoinPoint joinPoint, RateLimit rateLimit) throws Throwable {

        HttpServletRequest request = currentRequest();

        String clientId = clientIdentifierResolver.resolve(request);
        String key = rateLimitKeyResolver.resolve(clientId, joinPoint);

        boolean allowed = rateLimiter.isAllowed(key, rateLimit.limit(), rateLimit.duration());

        if (!allowed)
            throw new RateLimitExceededException("Too Many Requests");


        return joinPoint.proceed();
    }

    private HttpServletRequest currentRequest() {
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        return attributes != null ? attributes.getRequest() : null;
    }
}
