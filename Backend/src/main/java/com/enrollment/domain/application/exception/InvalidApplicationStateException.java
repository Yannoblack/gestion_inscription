package com.enrollment.domain.application.exception;

import com.enrollment.domain.shared.exception.BadRequestException;

/**
 * Exception thrown when an application is in an invalid state for the requested operation
 */
public class InvalidApplicationStateException extends BadRequestException {
    
    public InvalidApplicationStateException(String message) {
        super(message);
    }
    
    public InvalidApplicationStateException(String message, Throwable cause) {
        super(message, cause);
    }
}

