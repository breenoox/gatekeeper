package com.github.breenoox.gatekeeper_spring_boot_starter.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "gatekeeper.ratelimit")
public class GatekeeperRateLimitProperties {

    /**
     * Liga/desliga apenas o rate limit (não o "gatekeeper" inteiro).
     */
    private boolean enabled = true;

    /**
     * Prefixo das keys no Redis.
     * Ex: rate_limit:IP:metodo
     */
    private String keyPrefix = "rate_limit";
}