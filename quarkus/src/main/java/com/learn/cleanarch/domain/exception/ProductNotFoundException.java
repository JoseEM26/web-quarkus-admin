package com.learn.cleanarch.domain.exception;

public class ProductNotFoundException extends DomainException {
    public ProductNotFoundException(Long id) {
        super("Product not found with id: " + id, 404);
    }
}
