package com.enrollment.infrastructure.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Propriétés de configuration pour le support technique
 */
@Component
@ConfigurationProperties(prefix = "app.support")
@Data
public class SupportProperties {
    
    private String email;
    private String phone;
    private String message;
}
