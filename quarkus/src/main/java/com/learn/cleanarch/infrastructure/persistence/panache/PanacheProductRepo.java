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
}
