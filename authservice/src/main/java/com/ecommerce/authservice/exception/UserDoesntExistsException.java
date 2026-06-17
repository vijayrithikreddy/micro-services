package com.ecommerce.authservice.exception;

public class UserDoesntExistsException extends RuntimeException {
    public UserDoesntExistsException(String message) {
        super(message);
    }
}
