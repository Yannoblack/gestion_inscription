package com.enrollment.infrastructure.persistence.auth.adapter;

import com.enrollment.domain.auth.model.User;
import com.enrollment.domain.auth.port.output.UserRepository;
import com.enrollment.infrastructure.persistence.auth.entity.UserEntity;
import com.enrollment.infrastructure.persistence.auth.mapper.UserEntityMapper;
import com.enrollment.infrastructure.persistence.auth.repository.JpaUserRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Adapter implementing UserRepository port using JPA
 */
@Component
public class UserRepositoryAdapter implements UserRepository {
    
    private final JpaUserRepository jpaRepository;
    private final UserEntityMapper mapper;
    
    public UserRepositoryAdapter(JpaUserRepository jpaRepository, UserEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public User save(User user) {
        UserEntity entity = mapper.toEntity(user);
        UserEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
    
    @Override
    public Optional<User> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
    
    @Override
    public Optional<User> findByEmail(String email) {
        return jpaRepository.findByEmail(email)
                .map(mapper::toDomain);
    }
    
    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }
    
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}

