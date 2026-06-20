package com.learn.cleanarch.domain.repository;

import com.learn.cleanarch.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findById(Long id);
    List<Product> findAll();
    List<Product> findByCreatedBy(String username);
    List<Product> search(String query);
    long count();
    void delete(Long id);
    boolean existsById(Long id);
}
