package com.learn.cleanarch.application.usecase.product;

import com.learn.cleanarch.application.dto.request.UpdateProductRequest;
import com.learn.cleanarch.application.dto.response.ProductResponse;
import com.learn.cleanarch.application.mapper.ProductMapper;
import com.learn.cleanarch.domain.exception.ProductNotFoundException;
import com.learn.cleanarch.domain.model.Product;
import com.learn.cleanarch.domain.repository.ProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class UpdateProductUseCase {

    @Inject
    ProductRepository productRepository;

    @Inject
    ProductMapper productMapper;

    @Transactional
    public ProductResponse execute(Long id, UpdateProductRequest request) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException(id));

        product.update(request.name(), request.description(), request.price(), request.quantity());
        Product updated = productRepository.save(product);
        return productMapper.toResponse(updated);
    }
}
