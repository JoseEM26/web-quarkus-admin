package com.learn.cleanarch.application.dto.response;

import java.math.BigDecimal;

public record ProductStatsResponse(
    long total,
    long inStock,
    long outOfStock,
    BigDecimal totalValue,
    BigDecimal averagePrice
) {}
