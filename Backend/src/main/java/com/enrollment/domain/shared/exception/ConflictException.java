package com.enrollment.domain.shared.exception;

/**
 * Exception thrown when there's a conflict (e.g., duplicate resource)
 */
public class ConflictException extends DomainException {
    
    public ConflictException(String message) {
        super(message);
    }
    
    public ConflictException(String message, Throwable cause) {
        super(message, cause);
    }
}

