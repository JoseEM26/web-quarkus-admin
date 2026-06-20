package com.learn.cleanarch.application.usecase.product;

import com.learn.cleanarch.application.dto.response.ProductResponse;
import com.learn.cleanarch.application.mapper.ProductMapper;
import com.learn.cleanarch.domain.repository.ProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class GetProductsUseCase {

    @Inject
    ProductRepository productRepository;

    @Inject
    ProductMapper productMapper;

    public List<ProductResponse> execute() {
        return productMapper.toResponseList(productRepository.findAll());
    }
}
