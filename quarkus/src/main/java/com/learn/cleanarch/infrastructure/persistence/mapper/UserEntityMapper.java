package com.learn.cleanarch.infrastructure.persistence.mapper;

import com.learn.cleanarch.domain.model.User;
import com.learn.cleanarch.infrastructure.persistence.entity.UserJpaEntity;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UserEntityMapper {

    public User toDomain(UserJpaEntity entity) {
        if (entity == null) return null;
        User user = new User();
        user.setId(entity.id);
        user.setUsername(entity.username);
        user.setEmail(entity.email);
        user.setPasswordHash(entity.passwordHash);
        user.setRole(entity.role);
        user.setActive(entity.active);
        user.setCreatedAt(entity.createdAt);
        return user;
    }

    public UserJpaEntity toEntity(User user) {
        if (user == null) return null;
        UserJpaEntity entity = new UserJpaEntity();
        entity.id = user.getId();
        entity.username = user.getUsername();
        entity.email = user.getEmail();
        entity.passwordHash = user.getPasswordHash();
        entity.role = user.getRole();
        entity.active = user.isActive();
        entity.createdAt = user.getCreatedAt();
        return entity;
    }
}
