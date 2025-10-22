package com.enrollment.infrastructure.persistence.application.repository;

import com.enrollment.domain.application.model.ApplicationStatus;
import com.enrollment.infrastructure.persistence.application.entity.ApplicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JPA Repository for Application Entity
 */
@Repository
public interface JpaApplicationRepository extends JpaRepository<ApplicationEntity, Long> {
    
    List<ApplicationEntity> findByCandidateId(Long candidateId);
    
    List<ApplicationEntity> findByStatus(ApplicationStatus status);
}

