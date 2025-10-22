package com.enrollment.domain.application.port.input;

import com.enrollment.domain.application.model.Application;

/**
 * Use Case: Create a new application
 */
public interface CreateApplicationUseCase {
    
    Application execute(CreateApplicationCommand command);
    
    class CreateApplicationCommand {
        private final Long candidateId;
        
        public CreateApplicationCommand(Long candidateId) {
            this.candidateId = candidateId;
        }
        
        public Long getCandidateId() {
            return candidateId;
        }
    }
}

