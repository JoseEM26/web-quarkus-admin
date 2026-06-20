package com.learn.cleanarch.application.usecase.product;

import com.learn.cleanarch.domain.exception.ProductNotFoundException;
import com.learn.cleanarch.domain.repository.ProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class DeleteProductUseCase {

    @Inject
    ProductRepository productRepository;

    @Transactional
    public void execute(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        productRepository.delete(id);
    }
}
