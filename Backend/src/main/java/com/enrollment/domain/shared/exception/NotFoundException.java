package com.enrollment.domain.shared.exception;

/**
 * Exception thrown when an entity is not found
 */
public class NotFoundException extends DomainException {
    
    public NotFoundException(String message) {
        super(message);
    }
    
    public NotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}

