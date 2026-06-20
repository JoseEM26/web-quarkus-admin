package com.learn.cleanarch.domain.exception;

public class UserNotFoundException extends DomainException {
    public UserNotFoundException(String identifier) {
        super("User not found: " + identifier, 404);
    }
}
