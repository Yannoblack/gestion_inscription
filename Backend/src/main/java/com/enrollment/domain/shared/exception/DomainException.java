package com.enrollment.domain.shared.exception;

/**
 * Base class for all domain exceptions
 */
public class DomainException extends RuntimeException {
    
    public DomainException(String message) {
        super(message);
    }
    
    public DomainException(String message, Throwable cause) {
        super(message, cause);
    }
}

