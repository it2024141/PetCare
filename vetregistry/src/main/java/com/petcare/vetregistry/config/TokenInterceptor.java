package com.petcare.vetregistry.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Component
public class TokenInterceptor implements HandlerInterceptor {

    private final byte[] expectedHeader;

    public TokenInterceptor(@Value("${registry.api-token}") String token) {
        if (token == null || token.isBlank()) {
            throw new IllegalStateException("REGISTRY_TOKEN must not be empty");
        }
        this.expectedHeader = ("Bearer " + token).getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws IOException {

        String header = request.getHeader("Authorization");

        boolean valid = header != null
                && MessageDigest.isEqual(header.getBytes(StandardCharsets.UTF_8), expectedHeader);

        if (valid) {
            return true; // το αίτημα συνεχίζει προς τον controller
        }

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);   // 401
        response.setHeader("WWW-Authenticate", "Bearer");
        response.setContentType("application/json");
        response.getOutputStream().write("{\"error\":\"unauthorized\"}".getBytes(StandardCharsets.UTF_8));
        return false; // σταματά εδώ, ο controller δεν εκτελείται
    }
}