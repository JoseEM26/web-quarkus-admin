package com.learn.cleanarch.application.usecase.auth;

import com.learn.cleanarch.application.dto.request.RegisterRequest;
import com.learn.cleanarch.application.dto.response.AuthResponse;
import com.learn.cleanarch.application.dto.response.UserResponse;
import com.learn.cleanarch.application.mapper.UserMapper;
import com.learn.cleanarch.application.port.JwtPort;
import com.learn.cleanarch.application.port.PasswordPort;
import com.learn.cleanarch.domain.exception.UserAlreadyExistsException;
import com.learn.cleanarch.domain.model.Role;
import com.learn.cleanarch.domain.model.User;
import com.learn.cleanarch.domain.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.Set;

@ApplicationScoped
public class RegisterUseCase {

    @Inject
    UserRepository userRepository;

    @Inject
    PasswordPort passwordPort;

    @Inject
    JwtPort jwtPort;

    @Inject
    UserMapper userMapper;

    @Transactional
    public AuthResponse execute(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new UserAlreadyExistsException("username: " + request.username());
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new UserAlreadyExistsException("email: " + request.email());
        }

        String hashedPassword = passwordPort.hash(request.password());
        User user = new User(request.username(), request.email(), hashedPassword, Role.USER);
        User savedUser = userRepository.save(user);

        String token = jwtPort.generateToken(
            savedUser.getUsername(),
            Set.of(savedUser.getRole().name()),
            86400L
        );

        UserResponse userResponse = userMapper.toResponse(savedUser);
        return AuthResponse.of(token, 86400L, userResponse);
    }
}
