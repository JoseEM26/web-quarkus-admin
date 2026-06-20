package com.learn.cleanarch.application.port;

import java.util.Set;

public interface JwtPort {
    String generateToken(String subject, Set<String> roles, long expiresInSeconds);
    boolean validateToken(String token);
    String extractSubject(String token);
}
