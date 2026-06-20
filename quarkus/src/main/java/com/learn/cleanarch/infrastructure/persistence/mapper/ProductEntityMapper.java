package com.learn.cleanarch.infrastructure.persistence.mapper;

import com.learn.cleanarch.domain.model.Product;
import com.learn.cleanarch.infrastructure.persistence.entity.ProductJpaEntity;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class ProductEntityMapper {

    public Product toDomain(ProductJpaEntity entity) {
        if (entity == null) return null;
        Product product = new Product();
        product.setId(entity.id);
        product.setName(entity.name);
        product.setDescription(entity.description);
        product.setPrice(entity.price);
        product.setQuantity(entity.quantity);
        product.setCreatedBy(entity.createdBy);
        product.setCreatedAt(entity.createdAt);
        product.setUpdatedAt(entity.updatedAt);
        return product;
    }

    public ProductJpaEntity toEntity(Product product) {
        if (product == null) return null;
        ProductJpaEntity entity = new ProductJpaEntity();
        entity.id = product.getId();
        entity.name = product.getName();
        entity.description = product.getDescription();
        entity.price = product.getPrice();
        entity.quantity = product.getQuantity();
        entity.createdBy = product.getCreatedBy();
        entity.createdAt = product.getCreatedAt();
        entity.updatedAt = product.getUpdatedAt();
        return entity;
    }

    public List<Product> toDomainList(List<ProductJpaEntity> entities) {
        return entities.stream().map(this::toDomain).collect(Collectors.toList());
    }
}
