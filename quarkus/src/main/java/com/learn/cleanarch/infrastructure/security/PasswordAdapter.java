package com.learn.cleanarch.infrastructure.security;

import com.learn.cleanarch.application.port.PasswordPort;
import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.enterprise.context.ApplicationScoped;
import org.mindrot.jbcrypt.BCrypt;

@ApplicationScoped
public class PasswordAdapter implements PasswordPort {

    @Override
    public String hash(String plainPassword) {
        // BcryptUtil generates standard $2a$ MCF BCrypt hashes (10 rounds by default)
        return BcryptUtil.bcryptHash(plainPassword);
    }

    @Override
    public boolean verify(String plainPassword, String hashedPassword) {
        // jBCrypt correctly verifies $2a$/$2b$ hashes produced by both BcryptUtil and itself
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}
