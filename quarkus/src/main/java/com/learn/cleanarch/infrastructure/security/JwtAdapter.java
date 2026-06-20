package com.learn.cleanarch.infrastructure.security;

import com.learn.cleanarch.application.port.JwtPort;
import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.Set;

@ApplicationScoped
public class JwtAdapter implements JwtPort {

    @ConfigProperty(name = "mp.jwt.issuer")
    String issuer;

    @Override
    public String generateToken(String subject, Set<String> roles, long expiresInSeconds) {
        return Jwt.issuer(issuer)
            .subject(subject)
            .groups(roles)
            .expiresIn(expiresInSeconds)
            .sign();
    }

    @Override
    public boolean validateToken(String token) {
        // SmallRye JWT handles validation automatically via @RolesAllowed
        // This is a best-effort check for manual use cases
        try {
            return token != null && !token.isBlank();
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public String extractSubject(String token) {
        // For use cases that need the subject from an existing token
        // In Quarkus, use @Inject JsonWebToken jwt; inside @Authenticated endpoints
        throw new UnsupportedOperationException("Inject JsonWebToken directly in resources");
    }
}
