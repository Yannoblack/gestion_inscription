package com.enrollment.domain.auth.port.output;

import com.enrollment.domain.auth.model.User;

import java.util.Optional;

/**
 * User Repository Port (Output)
 * Interface to be implemented by infrastructure layer
 */
public interface UserRepository {
    
    /**
     * Save user
     * @param user User to save
     * @return Saved user
     */
    User save(User user);
    
    /**
     * Find user by ID
     * @param id User ID
     * @return Optional user
     */
    Optional<User> findById(Long id);
    
    /**
     * Find user by email
     * @param email User email
     * @return Optional user
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Check if user exists by email
     * @param email User email
     * @return true if exists
     */
    boolean existsByEmail(String email);
    
    /**
     * Delete user by ID
     * @param id User ID
     */
    void deleteById(Long id);
}

