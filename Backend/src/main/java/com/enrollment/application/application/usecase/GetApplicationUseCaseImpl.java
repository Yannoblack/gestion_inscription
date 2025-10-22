package com.enrollment.application.application.usecase;

import com.enrollment.domain.application.exception.ApplicationNotFoundException;
import com.enrollment.domain.application.model.Application;
import com.enrollment.domain.application.port.input.GetApplicationUseCase;
import com.enrollment.domain.application.port.output.ApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementation of Get Application Use Case
 */
@Service
@Transactional(readOnly = true)
public class GetApplicationUseCaseImpl implements GetApplicationUseCase {
    
    private final ApplicationRepository applicationRepository;
    
    public GetApplicationUseCaseImpl(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }
    
    @Override
    public Application execute(Long applicationId) {
        return applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ApplicationNotFoundException(applicationId));
    }
    
    @Override
    public List<Application> getByCandidate(Long candidateId) {
        return applicationRepository.findByCandidateId(candidateId);
    }
    
    @Override
    public List<Application> getAll() {
        return applicationRepository.findAll();
    }
}

