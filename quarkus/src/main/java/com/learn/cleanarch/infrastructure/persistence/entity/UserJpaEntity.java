package com.learn.cleanarch.infrastructure.persistence.entity;

import com.learn.cleanarch.domain.model.Role;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "app_user")
@SequenceGenerator(name = "app_user_seq", sequenceName = "app_user_seq", allocationSize = 1)
public class UserJpaEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "app_user_seq")
    public Long id;

    @Column(unique = true, nullable = false, length = 50)
    public String username;

    @Column(unique = true, nullable = false, length = 100)
    public String email;

    @Column(name = "password_hash", nullable = false)
    public String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    public Role role;

    @Column(nullable = false)
    public boolean active = true;

    @Column(name = "created_at", nullable = false)
    public LocalDateTime createdAt;
}
