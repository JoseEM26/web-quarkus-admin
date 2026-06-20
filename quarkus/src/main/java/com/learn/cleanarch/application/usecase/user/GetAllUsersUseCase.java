package com.learn.cleanarch.application.usecase.user;

import com.learn.cleanarch.application.dto.response.UserResponse;
import com.learn.cleanarch.application.mapper.UserMapper;
import com.learn.cleanarch.domain.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class GetAllUsersUseCase {

    @Inject
    UserRepository userRepository;

    @Inject
    UserMapper userMapper;

    public List<UserResponse> execute() {
        return userRepository.findAll().stream()
            .map(userMapper::toResponse)
            .collect(Collectors.toList());
    }
}
