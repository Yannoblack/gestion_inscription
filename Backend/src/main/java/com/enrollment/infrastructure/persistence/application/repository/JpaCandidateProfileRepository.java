package com.enrollment.infrastructure.persistence.application.repository;

import com.enrollment.infrastructure.persistence.application.entity.CandidateProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JPA Repository for Candidate Profile Entity
 */
@Repository
public interface JpaCandidateProfileRepository extends JpaRepository<CandidateProfileEntity, Long> {
    
    Optional<CandidateProfileEntity> findByUserId(Long userId);
}

