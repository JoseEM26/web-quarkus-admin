package com.learn.cleanarch.infrastructure.persistence.panache;

import com.learn.cleanarch.infrastructure.persistence.entity.UserJpaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class PanacheUserRepo implements PanacheRepositoryBase<UserJpaEntity, Long> {

    public Optional<UserJpaEntity> findByUsername(String username) {
        return find("username", username).firstResultOptional();
    }

    public Optional<UserJpaEntity> findByEmail(String email) {
        return find("email", email).firstResultOptional();
    }

    public boolean existsByUsername(String username) {
        return count("username", username) > 0;
    }

    public boolean existsByEmail(String email) {
        return count("email", email) > 0;
    }
}
