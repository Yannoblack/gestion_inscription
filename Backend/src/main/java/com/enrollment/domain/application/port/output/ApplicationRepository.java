package com.enrollment.domain.application.port.output;

import com.enrollment.domain.application.model.Application;
import com.enrollment.domain.application.model.ApplicationStatus;

import java.util.List;
import java.util.Optional;

/**
 * Application Repository Port (Output)
 */
public interface ApplicationRepository {
    
    Application save(Application application);
    
    Optional<Application> findById(Long id);
    
    List<Application> findByCandidateId(Long candidateId);
    
    List<Application> findByStatus(ApplicationStatus status);
    
    List<Application> findAll();
    
    void deleteById(Long id);
}

