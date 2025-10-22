package com.enrollment.domain.auth.exception;

import com.enrollment.domain.shared.exception.ConflictException;

/**
 * Exception thrown when trying to create a user that already exists
 */
public class UserAlreadyExistsException extends ConflictException {
    
    public UserAlreadyExistsException(String email) {
        super("User with email '" + email + "' already exists");
    }
    
    public UserAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}

