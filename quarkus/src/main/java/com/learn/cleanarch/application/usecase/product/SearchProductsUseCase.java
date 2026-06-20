package com.learn.cleanarch.application.usecase.product;

import com.learn.cleanarch.application.dto.response.ProductResponse;
import com.learn.cleanarch.application.mapper.ProductMapper;
import com.learn.cleanarch.domain.repository.ProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class SearchProductsUseCase {

    @Inject
    ProductRepository productRepository;

    @Inject
    ProductMapper productMapper;

    public List<ProductResponse> execute(String query) {
        return productRepository.search(query).stream()
            .map(productMapper::toResponse)
            .collect(Collectors.toList());
    }
}
