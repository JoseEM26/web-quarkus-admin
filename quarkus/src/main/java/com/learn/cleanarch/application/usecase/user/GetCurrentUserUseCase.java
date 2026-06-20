package com.learn.cleanarch.application.usecase.user;

import com.learn.cleanarch.application.dto.response.UserResponse;
import com.learn.cleanarch.application.mapper.UserMapper;
import com.learn.cleanarch.domain.exception.UserNotFoundException;
import com.learn.cleanarch.domain.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class GetCurrentUserUseCase {

    @Inject
    UserRepository userRepository;

    @Inject
    UserMapper userMapper;

    public UserResponse execute(String username) {
        return userRepository.findByUsername(username)
            .map(userMapper::toResponse)
            .orElseThrow(() -> new UserNotFoundException(username));
    }
}
