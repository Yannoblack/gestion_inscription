package com.enrollment.api.rest.application.response;

import com.enrollment.domain.application.model.Application;
import com.enrollment.domain.application.model.ApplicationStatus;

import java.time.LocalDateTime;

/**
 * Application Response DTO
 */
public class ApplicationResponse {
    
    private Long id;
    private Long candidateId;
    private ApplicationStatus status;
    private LocalDateTime submittedAt;
    private LocalDateTime updatedAt;
    private Integer priority;
    private Integer stepCompleted;
    private LocalDateTime createdAt;
    
    public static ApplicationResponse from(Application application) {
        ApplicationResponse response = new ApplicationResponse();
        response.setId(application.getId());
        response.setCandidateId(application.getCandidateId());
        response.setStatus(application.getStatus());
        response.setSubmittedAt(application.getSubmittedAt());
        response.setUpdatedAt(application.getUpdatedAt());
        response.setPriority(application.getPriority());
        response.setStepCompleted(application.getStepCompleted());
        response.setCreatedAt(application.getCreatedAt());
        return response;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getCandidateId() {
        return candidateId;
    }
    
    public void setCandidateId(Long candidateId) {
        this.candidateId = candidateId;
    }
    
    public ApplicationStatus getStatus() {
        return status;
    }
    
    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }
    
    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }
    
    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public Integer getPriority() {
        return priority;
    }
    
    public void setPriority(Integer priority) {
        this.priority = priority;
    }
    
    public Integer getStepCompleted() {
        return stepCompleted;
    }
    
    public void setStepCompleted(Integer stepCompleted) {
        this.stepCompleted = stepCompleted;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

