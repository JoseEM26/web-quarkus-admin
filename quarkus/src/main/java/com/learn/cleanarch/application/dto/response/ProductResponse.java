package com.learn.cleanarch.application.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(
    Long id,
    String name,
    String description,
    BigDecimal price,
    int quantity,
    boolean inStock,
    String createdBy,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
