package com.enrollment.domain.notification.port.output;

/**
 * Email Port
 */
public interface EmailPort {
    
    void send(String to, String subject, String body);
}

