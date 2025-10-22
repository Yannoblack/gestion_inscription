package com.enrollment.application.auth.usecase;

import com.enrollment.domain.auth.exception.UserAlreadyExistsException;
import com.enrollment.domain.auth.model.Role;
import com.enrollment.domain.auth.model.User;
import com.enrollment.domain.auth.port.input.RegisterUserUseCase;
import com.enrollment.domain.auth.port.output.PasswordEncoder;
import com.enrollment.domain.auth.port.output.UserRepository;
import com.enrollment.domain.application.model.CandidateProfile;
import com.enrollment.domain.application.port.output.CandidateProfileRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Implementation of Register User Use Case
 */
@Service
@Transactional
@Slf4j
public class RegisterUserUseCaseImpl implements RegisterUserUseCase {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CandidateProfileRepository candidateProfileRepository;
    
    public RegisterUserUseCaseImpl(UserRepository userRepository, 
                                  PasswordEncoder passwordEncoder,
                                  CandidateProfileRepository candidateProfileRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.candidateProfileRepository = candidateProfileRepository;
    }
    
    @Override
    public User execute(RegisterUserCommand command) {
        // Validate email is unique
        if (userRepository.existsByEmail(command.getEmail())) {
            throw new UserAlreadyExistsException(command.getEmail());
        }
        
        // Create user
        User user = new User();
        user.setEmail(command.getEmail());
        user.setPassword(passwordEncoder.encode(command.getPassword()));
        user.setFirstName(command.getFirstName());
        user.setLastName(command.getLastName());
        user.setPhone(command.getPhone());
        user.setEnabled(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        
        // Add default role (CANDIDATE)
        Set<Role> roles = new HashSet<>();
        roles.add(Role.ROLE_CANDIDATE);
        user.setRoles(roles);
        
        // Save user
        User savedUser = userRepository.save(user);
        
        // Create empty candidate profile automatically
        CandidateProfile profile = new CandidateProfile();
        profile.setUserId(savedUser.getId());
        profile.setCreatedAt(LocalDateTime.now());
        profile.setUpdatedAt(LocalDateTime.now());
        candidateProfileRepository.save(profile);
        
        log.info("Created user and candidate profile for: {}", savedUser.getEmail());
        
        return savedUser;
    }
}

