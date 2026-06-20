package com.learn.cleanarch.application.usecase.auth;

import com.learn.cleanarch.application.dto.request.LoginRequest;
import com.learn.cleanarch.application.dto.response.AuthResponse;
import com.learn.cleanarch.application.dto.response.UserResponse;
import com.learn.cleanarch.application.mapper.UserMapper;
import com.learn.cleanarch.application.port.JwtPort;
import com.learn.cleanarch.application.port.PasswordPort;
import com.learn.cleanarch.domain.exception.UnauthorizedException;
import com.learn.cleanarch.domain.exception.UserNotFoundException;
import com.learn.cleanarch.domain.model.User;
import com.learn.cleanarch.domain.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Set;

@ApplicationScoped
public class LoginUseCase {

    @Inject
    UserRepository userRepository;

    @Inject
    PasswordPort passwordPort;

    @Inject
    JwtPort jwtPort;

    @Inject
    UserMapper userMapper;

    public AuthResponse execute(LoginRequest request) {
        User user = userRepository.findByUsername(request.username())
            .orElseThrow(() -> new UserNotFoundException(request.username()));

        if (!user.isActive()) {
            throw new UnauthorizedException("Account is disabled");
        }

        if (!passwordPort.verify(request.password(), user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid credentials");
        }

        String token = jwtPort.generateToken(
            user.getUsername(),
            Set.of(user.getRole().name()),
            86400L
        );

        UserResponse userResponse = userMapper.toResponse(user);
        return AuthResponse.of(token, 86400L, userResponse);
    }
}
