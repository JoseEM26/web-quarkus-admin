package com.learn.cleanarch.domain.exception;

public class UnauthorizedException extends DomainException {
    public UnauthorizedException(String message) {
        super(message, 401);
    }
}
