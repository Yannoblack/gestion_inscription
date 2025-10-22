package com.enrollment.domain.auth.port.output;

import com.enrollment.domain.auth.model.User;

/**
 * Token Provider Port (Output)
 * Interface to be implemented by infrastructure layer
 */
public interface TokenProvider {
    
    /**
     * Generate token for user
     * @param user User
     * @return JWT token
     */
    String generateToken(User user);
    
    /**
     * Validate token
     * @param token JWT token
     * @return true if valid
     */
    boolean validateToken(String token);
    
    /**
     * Get user ID from token
     * @param token JWT token
     * @return User ID
     */
    Long getUserIdFromToken(String token);
    
    /**
     * Get token expiration time in milliseconds
     * @return Expiration time
     */
    long getExpirationTime();
}

