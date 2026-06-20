package com.learn.cleanarch.application.usecase.user;

import com.learn.cleanarch.application.dto.request.ChangeUserStatusRequest;
import com.learn.cleanarch.application.dto.response.UserResponse;
import com.learn.cleanarch.application.mapper.UserMapper;
import com.learn.cleanarch.domain.exception.UserNotFoundException;
import com.learn.cleanarch.domain.model.User;
import com.learn.cleanarch.domain.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ToggleUserStatusUseCase {

    @Inject
    UserRepository userRepository;

    @Inject
    UserMapper userMapper;

    @Transactional
    public UserResponse execute(Long id, ChangeUserStatusRequest request) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException(String.valueOf(id)));
        user.setActive(request.active());
        User saved = userRepository.save(user);
        return userMapper.toResponse(saved);
    }
}
