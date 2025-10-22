package com.enrollment.domain.application.model;

import com.enrollment.domain.shared.model.Gender;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Candidate Profile Domain Model
 */
public class CandidateProfile {
    
    private Long id;
    private Long userId;
    private LocalDate birthDate;
    private String nationality;
    private Gender gender;
    private String address;
    private String emergencyContact;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Business Logic
    public boolean isComplete() {
        return birthDate != null 
            && nationality != null && !nationality.trim().isEmpty()
            && gender != null
            && address != null && !address.trim().isEmpty()
            && emergencyContact != null && !emergencyContact.trim().isEmpty();
    }
    
    public int getAge() {
        if (birthDate == null) {
            return 0;
        }
        return LocalDate.now().getYear() - birthDate.getYear();
    }
    
    public boolean isEligibleByAge(int minAge, int maxAge) {
        int age = getAge();
        return age >= minAge && age <= maxAge;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public LocalDate getBirthDate() {
        return birthDate;
    }
    
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
    
    public String getNationality() {
        return nationality;
    }
    
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }
    
    public Gender getGender() {
        return gender;
    }
    
    public void setGender(Gender gender) {
        this.gender = gender;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getEmergencyContact() {
        return emergencyContact;
    }
    
    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}

