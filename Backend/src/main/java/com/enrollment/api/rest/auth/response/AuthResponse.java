package com.enrollment.api.rest.auth.response;

/**
 * Authentication Response DTO
 */
public class AuthResponse {
    
    private UserResponse user;
    private String token;
    private Long expiresIn;
    
    public AuthResponse() {
    }
    
    public AuthResponse(UserResponse user, String token, Long expiresIn) {
        this.user = user;
        this.token = token;
        this.expiresIn = expiresIn;
    }
    
    // Getters and Setters
    public UserResponse getUser() {
        return user;
    }
    
    public void setUser(UserResponse user) {
        this.user = user;
    }
    
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public Long getExpiresIn() {
        return expiresIn;
    }
    
    public void setExpiresIn(Long expiresIn) {
        this.expiresIn = expiresIn;
    }
}

