package com.enrollment.api.rest.auth.response;

import com.enrollment.application.auth.dto.UserDto;
import com.enrollment.domain.auth.model.AuthProvider;
import com.enrollment.domain.auth.model.Role;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * User Response DTO
 */
public class UserResponse {
    
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String phone;
    private AuthProvider provider;
    private Set<Role> roles;
    private Boolean enabled;
    private LocalDateTime createdAt;
    
    public UserResponse() {
    }
    
    public static UserResponse from(UserDto dto) {
        UserResponse response = new UserResponse();
        response.setId(dto.getId());
        response.setEmail(dto.getEmail());
        response.setFirstName(dto.getFirstName());
        response.setLastName(dto.getLastName());
        response.setPhone(dto.getPhone());
        response.setProvider(dto.getProvider());
        response.setRoles(dto.getRoles());
        response.setEnabled(dto.getEnabled());
        response.setCreatedAt(dto.getCreatedAt());
        return response;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public AuthProvider getProvider() {
        return provider;
    }
    
    public void setProvider(AuthProvider provider) {
        this.provider = provider;
    }
    
    public Set<Role> getRoles() {
        return roles;
    }
    
    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
    
    public Boolean getEnabled() {
        return enabled;
    }
    
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

