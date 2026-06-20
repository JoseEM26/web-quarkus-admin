package com.learn.cleanarch.application.usecase.product;

import com.learn.cleanarch.application.dto.response.ProductStatsResponse;
import com.learn.cleanarch.domain.model.Product;
import com.learn.cleanarch.domain.repository.ProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@ApplicationScoped
public class GetProductStatsUseCase {

    @Inject
    ProductRepository productRepository;

    public ProductStatsResponse execute() {
        List<Product> products = productRepository.findAll();
        long inStock = products.stream().filter(Product::isInStock).count();
        BigDecimal totalValue = products.stream()
            .map(p -> p.getPrice().multiply(BigDecimal.valueOf(p.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal averagePrice = products.isEmpty() ? BigDecimal.ZERO :
            products.stream().map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(products.size()), 2, RoundingMode.HALF_UP);
        return new ProductStatsResponse(
            products.size(),
            inStock,
            products.size() - inStock,
            totalValue,
            averagePrice
        );
    }
}
