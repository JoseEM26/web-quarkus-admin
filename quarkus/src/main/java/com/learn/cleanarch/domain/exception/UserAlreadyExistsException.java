package com.learn.cleanarch.domain.exception;

public class UserAlreadyExistsException extends DomainException {
    public UserAlreadyExistsException(String field) {
        super("User already exists with " + field, 409);
    }
}
