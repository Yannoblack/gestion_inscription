package com.enrollment.domain.auth.port.input;

import com.enrollment.domain.auth.model.User;

/**
 * Use Case: Register a new user
 * Port d'entrée pour l'enregistrement d'un utilisateur
 */
public interface RegisterUserUseCase {
    
    /**
     * Register a new user in the system
     * @param command Registration command
     * @return Registered user
     * @throws com.enrollment.domain.auth.exception.UserAlreadyExistsException if user already exists
     */
    User execute(RegisterUserCommand command);
    
    /**
     * Command for registering a user
     */
    class RegisterUserCommand {
        private final String email;
        private final String password;
        private final String firstName;
        private final String lastName;
        private final String phone;
        
        public RegisterUserCommand(String email, String password, String firstName, String lastName, String phone) {
            this.email = email;
            this.password = password;
            this.firstName = firstName;
            this.lastName = lastName;
            this.phone = phone;
        }
        
        public String getEmail() {
            return email;
        }
        
        public String getPassword() {
            return password;
        }
        
        public String getFirstName() {
            return firstName;
        }
        
        public String getLastName() {
            return lastName;
        }
        
        public String getPhone() {
            return phone;
        }
    }
}

