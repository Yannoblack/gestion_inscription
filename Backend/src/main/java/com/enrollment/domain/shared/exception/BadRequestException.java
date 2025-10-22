package com.enrollment.domain.shared.exception;

/**
 * Exception thrown when a request is invalid
 */
public class BadRequestException extends DomainException {
    
    public BadRequestException(String message) {
        super(message);
    }
    
    public BadRequestException(String message, Throwable cause) {
        super(message, cause);
    }
}

