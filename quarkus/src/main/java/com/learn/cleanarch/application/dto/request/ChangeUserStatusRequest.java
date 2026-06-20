package com.learn.cleanarch.application.dto.request;

import jakarta.validation.constraints.NotNull;

public record ChangeUserStatusRequest(
    @NotNull(message = "Active field is required") Boolean active
) {}
