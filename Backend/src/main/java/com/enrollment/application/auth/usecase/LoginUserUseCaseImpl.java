package com.enrollment.application.auth.usecase;

import com.enrollment.domain.auth.exception.InvalidCredentialsException;
import com.enrollment.domain.auth.exception.UserNotFoundException;
import com.enrollment.domain.auth.model.User;
import com.enrollment.domain.auth.port.input.LoginUserUseCase;
import com.enrollment.domain.auth.port.output.PasswordEncoder;
import com.enrollment.domain.auth.port.output.TokenProvider;
import com.enrollment.domain.auth.port.output.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of Login User Use Case
 */
@Service
@Transactional(readOnly = true)
public class LoginUserUseCaseImpl implements LoginUserUseCase {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenProvider tokenProvider;
    
    public LoginUserUseCaseImpl(UserRepository userRepository, 
                                PasswordEncoder passwordEncoder,
                                TokenProvider tokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }
    
    @Override
    public AuthenticationResult execute(LoginCommand command) {
        // Find user by email
        User user = userRepository.findByEmail(command.getEmail())
                .orElseThrow(() -> new UserNotFoundException(command.getEmail()));
        
        // Verify password
        if (!passwordEncoder.matches(command.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
        
        // Check if user is enabled
        if (!user.isEnabled()) {
            throw new InvalidCredentialsException("User account is disabled");
        }
        
        // Generate token
        String token = tokenProvider.generateToken(user);
        long expiresIn = tokenProvider.getExpirationTime();
        
        return new AuthenticationResult(user, token, expiresIn);
    }
}

