package com.enrollment.domain.auth.port.output;

/**
 * Password Encoder Port (Output)
 * Interface to be implemented by infrastructure layer
 */
public interface PasswordEncoder {
    
    /**
     * Encode raw password
     * @param rawPassword Raw password
     * @return Encoded password
     */
    String encode(String rawPassword);
    
    /**
     * Check if raw password matches encoded password
     * @param rawPassword Raw password
     * @param encodedPassword Encoded password
     * @return true if matches
     */
    boolean matches(String rawPassword, String encodedPassword);
}

