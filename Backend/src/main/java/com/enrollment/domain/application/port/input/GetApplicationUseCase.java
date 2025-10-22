package com.enrollment.domain.application.port.input;

import com.enrollment.domain.application.model.Application;

import java.util.List;

/**
 * Use Case: Get application(s)
 */
public interface GetApplicationUseCase {
    
    Application execute(Long applicationId);
    
    List<Application> getByCandidate(Long candidateId);
    
    List<Application> getAll();
}

