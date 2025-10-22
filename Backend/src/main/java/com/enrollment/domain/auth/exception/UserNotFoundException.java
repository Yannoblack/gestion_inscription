package com.enrollment.domain.auth.exception;

import com.enrollment.domain.shared.exception.NotFoundException;

/**
 * Exception thrown when a user is not found
 */
public class UserNotFoundException extends NotFoundException {
    
    public UserNotFoundException(Long userId) {
        super("User with ID '" + userId + "' not found");
    }
    
    public UserNotFoundException(String email) {
        super("User with email '" + email + "' not found");
    }
    
    public UserNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}

