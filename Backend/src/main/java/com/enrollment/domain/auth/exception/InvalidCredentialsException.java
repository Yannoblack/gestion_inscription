package com.enrollment.domain.auth.exception;

import com.enrollment.domain.shared.exception.DomainException;

/**
 * Exception thrown when user credentials are invalid
 */
public class InvalidCredentialsException extends DomainException {
    
    public InvalidCredentialsException(String message) {
        super(message);
    }
    
    public InvalidCredentialsException(String message, Throwable cause) {
        super(message, cause);
    }
}

