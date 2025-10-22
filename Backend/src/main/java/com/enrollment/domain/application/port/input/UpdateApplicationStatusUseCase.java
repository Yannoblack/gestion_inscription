package com.enrollment.domain.application.port.input;

import com.enrollment.domain.application.model.Application;
import com.enrollment.domain.application.model.ApplicationStatus;

/**
 * Use Case: Update application status
 */
public interface UpdateApplicationStatusUseCase {
    
    Application execute(UpdateStatusCommand command);
    
    class UpdateStatusCommand {
        private final Long applicationId;
        private final ApplicationStatus newStatus;
        private final String reason;
        
        public UpdateStatusCommand(Long applicationId, ApplicationStatus newStatus, String reason) {
            this.applicationId = applicationId;
            this.newStatus = newStatus;
            this.reason = reason;
        }
        
        public Long getApplicationId() {
            return applicationId;
        }
        
        public ApplicationStatus getNewStatus() {
            return newStatus;
        }
        
        public String getReason() {
            return reason;
        }
    }
}

