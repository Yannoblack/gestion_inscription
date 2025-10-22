package com.enrollment.application.application.usecase;

import com.enrollment.domain.application.exception.ApplicationNotFoundException;
import com.enrollment.domain.application.model.Application;
import com.enrollment.domain.application.model.ApplicationStatus;
import com.enrollment.domain.application.port.input.UpdateApplicationStatusUseCase;
import com.enrollment.domain.application.port.output.ApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of Update Application Status Use Case
 */
@Service
@Transactional
public class UpdateApplicationStatusUseCaseImpl implements UpdateApplicationStatusUseCase {
    
    private final ApplicationRepository applicationRepository;
    
    public UpdateApplicationStatusUseCaseImpl(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }
    
    @Override
    public Application execute(UpdateStatusCommand command) {
        Application application = applicationRepository.findById(command.getApplicationId())
                .orElseThrow(() -> new ApplicationNotFoundException(command.getApplicationId()));
        
        // Update status based on command
        switch (command.getNewStatus()) {
            case APPROVED:
                application.approve();
                break;
            case REJECTED:
                application.reject(command.getReason());
                break;
            case IN_REVIEW:
                application.startReview();
                break;
            case PREVALIDATED:
                application.preValidate();
                break;
            default:
                throw new IllegalArgumentException("Invalid status: " + command.getNewStatus());
        }
        
        return applicationRepository.save(application);
    }
}

