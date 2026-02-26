package com.github.breenoox.gatekeeper_spring_boot_starter.exception;

public class RateLimitExceededException extends RuntimeException {
    public RateLimitExceededException(String message) {
        super(message);
    }
}
