package com.enrollment.application.auth.usecase;

import com.enrollment.domain.auth.exception.UserNotFoundException;
import com.enrollment.domain.auth.model.User;
import com.enrollment.domain.auth.port.input.GetUserUseCase;
import com.enrollment.domain.auth.port.output.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of Get User Use Case
 */
@Service
@Transactional(readOnly = true)
public class GetUserUseCaseImpl implements GetUserUseCase {
    
    private final UserRepository userRepository;
    
    public GetUserUseCaseImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    @Override
    public User execute(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
    }
    
    @Override
    public User executeByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));
    }
}

