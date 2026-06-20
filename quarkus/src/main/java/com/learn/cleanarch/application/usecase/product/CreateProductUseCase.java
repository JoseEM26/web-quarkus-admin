package com.learn.cleanarch.application.usecase.product;

import com.learn.cleanarch.application.dto.request.CreateProductRequest;
import com.learn.cleanarch.application.dto.response.ProductResponse;
import com.learn.cleanarch.application.mapper.ProductMapper;
import com.learn.cleanarch.domain.model.Product;
import com.learn.cleanarch.domain.repository.ProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CreateProductUseCase {

    @Inject
    ProductRepository productRepository;

    @Inject
    ProductMapper productMapper;

    @Transactional
    public ProductResponse execute(CreateProductRequest request, String createdBy) {
        Product product = new Product(
            request.name(),
            request.description(),
            request.price(),
            request.quantity(),
            createdBy
        );
        Product saved = productRepository.save(product);
        return productMapper.toResponse(saved);
    }
}
