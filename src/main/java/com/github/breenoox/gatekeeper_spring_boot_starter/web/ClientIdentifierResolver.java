package com.github.breenoox.gatekeeper_spring_boot_starter.web;

import jakarta.servlet.http.HttpServletRequest;

public interface ClientIdentifierResolver {
    String resolve(HttpServletRequest request);
}
