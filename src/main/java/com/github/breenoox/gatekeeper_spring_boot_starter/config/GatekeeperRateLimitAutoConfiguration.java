package com.github.breenoox.gatekeeper_spring_boot_starter.config;

import com.github.breenoox.gatekeeper_spring_boot_starter.aspect.RateLimitAspect;
import com.github.breenoox.gatekeeper_spring_boot_starter.key.DefaultRateLimitKeyResolver;
import com.github.breenoox.gatekeeper_spring_boot_starter.key.RateLimitKeyResolver;
import com.github.breenoox.gatekeeper_spring_boot_starter.limiter.RateLimiter;
import com.github.breenoox.gatekeeper_spring_boot_starter.limiter.redis.RedisRateLimiter;
import com.github.breenoox.gatekeeper_spring_boot_starter.web.ClientIdentifierResolver;
import com.github.breenoox.gatekeeper_spring_boot_starter.web.IpClientIdentifierResolver;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@AutoConfiguration
@EnableConfigurationProperties(GatekeeperRateLimitProperties.class)
@ConditionalOnProperty(prefix = "gatekeeper.ratelimit", name = "enabled", havingValue = "true", matchIfMissing = true)
@ConditionalOnClass({RedisTemplate.class, RedisConnectionFactory.class, RateLimitAspect.class})
public class GatekeeperRateLimitAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);

        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        template.setHashKeySerializer(new StringRedisSerializer());
        template.setHashValueSerializer(new GenericJackson2JsonRedisSerializer());

        template.afterPropertiesSet();
        return template;
    }

    @Bean
    @ConditionalOnMissingBean
    public RedisScript<Long> rateLimitScript() {
        DefaultRedisScript<Long> script = new DefaultRedisScript<>();
        script.setLocation(new ClassPathResource("redis/rate_limit.lua"));
        script.setResultType(Long.class);
        return script;
    }

    @Bean
    @ConditionalOnMissingBean
    public RateLimiter rateLimiter(RedisTemplate<String, Object> redisTemplate, RedisScript<Long> rateLimitScript) {
        return new RedisRateLimiter(redisTemplate, rateLimitScript);
    }

    @Bean
    @ConditionalOnMissingBean
    public ClientIdentifierResolver clientIdentifierResolver() {
        return new IpClientIdentifierResolver();
    }

    @Bean
    @ConditionalOnMissingBean
    public RateLimitKeyResolver rateLimitKeyResolver(GatekeeperRateLimitProperties properties) {
        return new DefaultRateLimitKeyResolver(properties);
    }

    @Bean
    @ConditionalOnMissingBean
    public RateLimitAspect rateLimitAspect(
            RateLimiter rateLimiter,
            ClientIdentifierResolver clientIdentifierResolver,
            RateLimitKeyResolver rateLimitKeyResolver
    ) {
        return new RateLimitAspect(rateLimiter, clientIdentifierResolver, rateLimitKeyResolver);
    }
}