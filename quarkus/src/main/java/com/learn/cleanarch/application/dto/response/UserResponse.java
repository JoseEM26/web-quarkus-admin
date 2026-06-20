package com.learn.cleanarch.application.dto.response;

import com.learn.cleanarch.domain.model.Role;
import java.time.LocalDateTime;

public record UserResponse(
    Long id,
    String username,
    String email,
    Role role,
    boolean active,
    LocalDateTime createdAt
) {}
