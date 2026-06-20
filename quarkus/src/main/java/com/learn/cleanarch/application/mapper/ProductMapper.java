package com.learn.cleanarch.application.mapper;

import com.learn.cleanarch.application.dto.response.ProductResponse;
import com.learn.cleanarch.domain.model.Product;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class ProductMapper {

    public ProductResponse toResponse(Product product) {
        if (product == null) return null;
        return new ProductResponse(
            product.getId(),
            product.getName(),
            product.getDescription(),
            product.getPrice(),
            product.getQuantity(),
            product.isInStock(),
            product.getCreatedBy(),
            product.getCreatedAt(),
            product.getUpdatedAt()
        );
    }

    public List<ProductResponse> toResponseList(List<Product> products) {
        return products.stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }
}
