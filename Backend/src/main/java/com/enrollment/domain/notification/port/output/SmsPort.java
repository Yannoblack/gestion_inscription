package com.enrollment.domain.notification.port.output;

/**
 * SMS Port
 */
public interface SmsPort {
    
    void send(String phoneNumber, String message);
}

