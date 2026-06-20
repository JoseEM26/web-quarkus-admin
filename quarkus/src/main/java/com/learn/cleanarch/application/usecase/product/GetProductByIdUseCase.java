package com.learn.cleanarch.application.usecase.product;

import com.learn.cleanarch.application.dto.response.ProductResponse;
import com.learn.cleanarch.application.mapper.ProductMapper;
import com.learn.cleanarch.domain.exception.ProductNotFoundException;
import com.learn.cleanarch.domain.repository.ProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class GetProductByIdUseCase {

    @Inject
    ProductRepository productRepository;

    @Inject
    ProductMapper productMapper;

    public ProductResponse execute(Long id) {
        return productRepository.findById(id)
            .map(productMapper::toResponse)
            .orElseThrow(() -> new ProductNotFoundException(id));
    }
}
