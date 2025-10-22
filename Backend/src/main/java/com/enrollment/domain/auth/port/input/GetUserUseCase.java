package com.enrollment.domain.auth.port.input;

import com.enrollment.domain.auth.model.User;

/**
 * Use Case: Get user information
 * Port d'entrée pour récupérer les informations d'un utilisateur
 */
public interface GetUserUseCase {
    
    /**
     * Get user by ID
     * @param userId User ID
     * @return User
     * @throws com.enrollment.domain.auth.exception.UserNotFoundException if user not found
     */
    User execute(Long userId);
    
    /**
     * Get user by email
     * @param email User email
     * @return User
     * @throws com.enrollment.domain.auth.exception.UserNotFoundException if user not found
     */
    User executeByEmail(String email);
}

