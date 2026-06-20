package com.learn.cleanarch.application.port;

public interface PasswordPort {
    String hash(String plainPassword);
    boolean verify(String plainPassword, String hashedPassword);
}
