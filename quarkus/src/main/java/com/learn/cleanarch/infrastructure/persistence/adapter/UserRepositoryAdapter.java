package com.learn.cleanarch.infrastructure.persistence.adapter;

import com.learn.cleanarch.domain.model.User;
import com.learn.cleanarch.domain.repository.UserRepository;
import com.learn.cleanarch.infrastructure.persistence.entity.UserJpaEntity;
import com.learn.cleanarch.infrastructure.persistence.mapper.UserEntityMapper;
import com.learn.cleanarch.infrastructure.persistence.panache.PanacheUserRepo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
public class UserRepositoryAdapter implements UserRepository {

    @Inject
    PanacheUserRepo panacheUserRepo;

    @Inject
    UserEntityMapper mapper;

    @Override
    public User save(User user) {
        UserJpaEntity entity = mapper.toEntity(user);
        if (entity.id == null) {
            panacheUserRepo.persist(entity);
        } else {
            entity = panacheUserRepo.getEntityManager().merge(entity);
        }
        return mapper.toDomain(entity);
    }

    @Override
    public Optional<User> findById(Long id) {
        return panacheUserRepo.findByIdOptional(id).map(mapper::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return panacheUserRepo.findByUsername(username).map(mapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return panacheUserRepo.findByEmail(email).map(mapper::toDomain);
    }

    @Override
    public List<User> findAll() {
        return panacheUserRepo.listAll().stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public boolean existsByUsername(String username) {
        return panacheUserRepo.existsByUsername(username);
    }

    @Override
    public boolean existsByEmail(String email) {
        return panacheUserRepo.existsByEmail(email);
    }

    @Override
    public void delete(Long id) {
        panacheUserRepo.deleteById(id);
    }
}
