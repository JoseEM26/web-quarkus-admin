package com.learn.cleanarch.infrastructure.persistence.adapter;

import com.learn.cleanarch.domain.model.Product;
import com.learn.cleanarch.domain.repository.ProductRepository;
import com.learn.cleanarch.infrastructure.persistence.entity.ProductJpaEntity;
import com.learn.cleanarch.infrastructure.persistence.mapper.ProductEntityMapper;
import com.learn.cleanarch.infrastructure.persistence.panache.PanacheProductRepo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProductRepositoryAdapter implements ProductRepository {

    @Inject
    PanacheProductRepo panacheProductRepo;

    @Inject
    ProductEntityMapper mapper;

    @Override
    public Product save(Product product) {
        ProductJpaEntity entity = mapper.toEntity(product);
        if (entity.id == null) {
            panacheProductRepo.persist(entity);
        } else {
            entity = panacheProductRepo.getEntityManager().merge(entity);
        }
        return mapper.toDomain(entity);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return panacheProductRepo.findByIdOptional(id).map(mapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return mapper.toDomainList(panacheProductRepo.listAll());
    }

    @Override
    public List<Product> findByCreatedBy(String username) {
        return mapper.toDomainList(panacheProductRepo.findByCreatedBy(username));
    }

    @Override
    public List<Product> search(String query) {
        return mapper.toDomainList(panacheProductRepo.search(query));
    }

    @Override
    public long count() {
        return panacheProductRepo.count();
    }

    @Override
    public void delete(Long id) {
        panacheProductRepo.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return panacheProductRepo.findByIdOptional(id).isPresent();
    }
}
