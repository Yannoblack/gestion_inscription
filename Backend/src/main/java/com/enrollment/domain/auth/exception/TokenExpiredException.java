package com.enrollment.domain.auth.exception;

import com.enrollment.domain.shared.exception.DomainException;

/**
 * Exception thrown when a token has expired
 */
public class TokenExpiredException extends DomainException {
    
    public TokenExpiredException(String message) {
        super(message);
    }
    
    public TokenExpiredException(String message, Throwable cause) {
        super(message, cause);
    }
}

