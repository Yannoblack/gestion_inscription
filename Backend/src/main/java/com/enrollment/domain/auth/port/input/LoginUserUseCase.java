package com.enrollment.domain.auth.port.input;

import com.enrollment.domain.auth.model.User;

/**
 * Use Case: Login user
 * Port d'entrée pour la connexion d'un utilisateur
 */
public interface LoginUserUseCase {
    
    /**
     * Authenticate user and generate token
     * @param command Login command
     * @return Authentication result with token
     * @throws com.enrollment.domain.auth.exception.InvalidCredentialsException if credentials are invalid
     */
    AuthenticationResult execute(LoginCommand command);
    
    /**
     * Command for user login
     */
    class LoginCommand {
        private final String email;
        private final String password;
        
        public LoginCommand(String email, String password) {
            this.email = email;
            this.password = password;
        }
        
        public String getEmail() {
            return email;
        }
        
        public String getPassword() {
            return password;
        }
    }
    
    /**
     * Result of authentication
     */
    class AuthenticationResult {
        private final User user;
        private final String token;
        private final long expiresIn;
        
        public AuthenticationResult(User user, String token, long expiresIn) {
            this.user = user;
            this.token = token;
            this.expiresIn = expiresIn;
        }
        
        public User getUser() {
            return user;
        }
        
        public String getToken() {
            return token;
        }
        
        public long getExpiresIn() {
            return expiresIn;
        }
    }
}

