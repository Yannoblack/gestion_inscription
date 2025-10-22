package com.enrollment.domain.auth.model;

/**
 * Role Enum
 * Represents user roles in the system
 */
public enum Role {
    ROLE_CANDIDATE,
    ROLE_AGENT,
    ROLE_ADMIN;
    
    public String getAuthority() {
        return this.name();
    }
}

