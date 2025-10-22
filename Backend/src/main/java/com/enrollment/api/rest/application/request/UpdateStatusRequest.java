package com.enrollment.api.rest.application.request;

import com.enrollment.domain.application.model.ApplicationStatus;
import jakarta.validation.constraints.NotNull;

/**
 * Update Status Request DTO
 */
public class UpdateStatusRequest {
    
    @NotNull(message = "Status is required")
    private ApplicationStatus status;
    
    private String reason;
    
    public ApplicationStatus getStatus() {
        return status;
    }
    
    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }
    
    public String getReason() {
        return reason;
    }
    
    public void setReason(String reason) {
        this.reason = reason;
    }
}

