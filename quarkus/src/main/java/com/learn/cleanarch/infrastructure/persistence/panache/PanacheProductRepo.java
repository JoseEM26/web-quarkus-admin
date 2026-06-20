package com.learn.cleanarch.infrastructure.persistence.panache;

import com.learn.cleanarch.infrastructure.persistence.entity.ProductJpaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class PanacheProductRepo implements PanacheRepositoryBase<ProductJpaEntity, Long> {

    public List<ProductJpaEntity> findByCreatedBy(String username) {
        return list("createdBy", username);
    }

    public List<ProductJpaEntity> search(String query) {
        String q = "%" + query.toLowerCase() + "%";
        return list("LOWER(name) LIKE ?1 OR LOWER(description) LIKE ?1", q);
    }
}
