package com.learn.cleanarch.infrastructure.config;

import com.learn.cleanarch.application.port.PasswordPort;
import com.learn.cleanarch.domain.model.Role;
import com.learn.cleanarch.domain.model.User;
import com.learn.cleanarch.domain.repository.UserRepository;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

/**
 * Seeds default users on startup. Runs in every profile so that both
 * dev/prod (PostgreSQL) and test (H2) have a known admin account available.
 *
 * Default credentials:
 *   admin / admin123  (ADMIN role)
 *   user1 / user123   (USER role)
 */
@ApplicationScoped
public class DevDataSeeder {

    private static final Logger LOG = Logger.getLogger(DevDataSeeder.class);

    @Inject
    UserRepository userRepository;

    @Inject
    PasswordPort passwordPort;

    @Transactional
    void onStart(@Observes StartupEvent ev) {
        seedUser("admin", "admin@example.com", "admin123", Role.ADMIN);
        seedUser("user1", "user1@example.com", "user123", Role.USER);
    }

    private void seedUser(String username, String email, String password, Role role) {
        if (userRepository.existsByUsername(username)) {
            return;
        }
        User user = new User(username, email, passwordPort.hash(password), role);
        userRepository.save(user);
        LOG.infof("Seeded user '%s' with role %s", username, role);
    }
}
