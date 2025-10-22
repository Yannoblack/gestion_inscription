package com.enrollment.api.rest.application.request;

import jakarta.validation.constraints.NotNull;

/**
 * Create Application Request DTO
 */
public class CreateApplicationRequest {
    
    @NotNull(message = "Candidate ID is required")
    private Long candidateId;
    
    public Long getCandidateId() {
        return candidateId;
    }
    
    public void setCandidateId(Long candidateId) {
        this.candidateId = candidateId;
    }
}

