package com.enrollment.domain.application.model;

import java.time.LocalDateTime;

/**
 * Application Domain Model (Pure business logic)
 */
public class Application {
    
    private Long id;
    private Long candidateId;
    private ApplicationStatus status;
    private LocalDateTime submittedAt;
    private LocalDateTime updatedAt;
    private Integer priority;
    private Integer stepCompleted;
    private LocalDateTime createdAt;
    private LocalDateTime lastModifiedAt;
    
    public Application() {
        this.status = ApplicationStatus.DRAFT;
        this.priority = 0;
        this.stepCompleted = 0;
    }
    
    // Business Logic Methods
    public boolean canBeSubmitted() {
        // Validation complète: statut DRAFT + 3 étapes complétées minimum
        return this.status == ApplicationStatus.DRAFT && this.stepCompleted >= 3;
    }
    
    public boolean canBeSubmittedForTesting() {
        // Exception pour les utilisateurs de test: seulement vérifier le statut DRAFT
        return this.status == ApplicationStatus.DRAFT;
    }
    
    public void submit() {
        if (!canBeSubmitted()) {
            throw new IllegalStateException("Application cannot be submitted in current state");
        }
        this.status = ApplicationStatus.PREVALIDATED;
        this.submittedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public void submitForTesting() {
        // Soumission pour tests (sans validation des étapes)
        if (!canBeSubmittedForTesting()) {
            throw new IllegalStateException("Application cannot be submitted in current state");
        }
        this.status = ApplicationStatus.PREVALIDATED;
        this.submittedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public boolean canBePreValidated() {
        return this.status == ApplicationStatus.DRAFT;
    }
    
    public void preValidate() {
        if (!canBePreValidated()) {
            throw new IllegalStateException("Application cannot be pre-validated");
        }
        this.status = ApplicationStatus.PREVALIDATED;
        this.updatedAt = LocalDateTime.now();
    }
    
    public boolean canBeReviewed() {
        return this.status == ApplicationStatus.PREVALIDATED;
    }
    
    public void startReview() {
        if (!canBeReviewed()) {
            throw new IllegalStateException("Application cannot be reviewed");
        }
        this.status = ApplicationStatus.IN_REVIEW;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void approve() {
        this.status = ApplicationStatus.APPROVED;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void reject(String reason) {
        this.status = ApplicationStatus.REJECTED;
        this.updatedAt = LocalDateTime.now();
    }
    
    public boolean isDraft() {
        return status == ApplicationStatus.DRAFT;
    }
    
    public boolean isSubmitted() {
        return status != ApplicationStatus.DRAFT;
    }
    
    public boolean isApproved() {
        return status == ApplicationStatus.APPROVED;
    }
    
    public boolean isRejected() {
        return status == ApplicationStatus.REJECTED;
    }
    
    public void incrementStep() {
        this.stepCompleted++;
    }
    
    public void updatePriority(Integer newPriority) {
        if (newPriority < 0) {
            throw new IllegalArgumentException("Priority cannot be negative");
        }
        this.priority = newPriority;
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
    
    public LocalDateTime getLastModifiedAt() {
        return lastModifiedAt;
    }
    
    public void setLastModifiedAt(LocalDateTime lastModifiedAt) {
        this.lastModifiedAt = lastModifiedAt;
    }
}

