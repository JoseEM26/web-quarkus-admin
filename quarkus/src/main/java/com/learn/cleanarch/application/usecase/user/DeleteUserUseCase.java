package com.learn.cleanarch.application.usecase.user;

import com.learn.cleanarch.domain.exception.UserNotFoundException;
import com.learn.cleanarch.domain.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class DeleteUserUseCase {

    @Inject
    UserRepository userRepository;

    @Transactional
    public void execute(Long id) {
        userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException(String.valueOf(id)));
        userRepository.delete(id);
    }
}
