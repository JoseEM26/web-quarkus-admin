package com.learn.cleanarch.application.dto.request;

import com.learn.cleanarch.domain.model.Role;
import jakarta.validation.constraints.NotNull;

public record ChangeUserRoleRequest(
    @NotNull(message = "Role is required") Role role
) {}
