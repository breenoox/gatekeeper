package com.github.breenoox.gatekeeper_spring_boot_starter.web;

import jakarta.servlet.http.HttpServletRequest;

public class IpClientIdentifierResolver implements ClientIdentifierResolver{

    @Override
    public String resolve(HttpServletRequest request) {
        if (request == null) return "unknown";

        String xff = request.getHeader("X-Forwarded-For");

        if(xff != null && !xff.isEmpty()){
            String first = xff.split(",")[0].trim();
            if(!first.isBlank()) return first;
        }

        return request.getRemoteAddr();
    }
}
