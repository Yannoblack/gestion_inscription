package com.enrollment.application.notification.usecase;

import com.enrollment.domain.notification.model.Notification;
import com.enrollment.domain.notification.model.NotificationChannel;
import com.enrollment.domain.notification.port.input.SendNotificationUseCase;
import com.enrollment.domain.notification.port.output.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

/**
 * Implementation of Send Notification Use Case
 */
@Service
@Transactional
@Slf4j
public class SendNotificationUseCaseImpl implements SendNotificationUseCase {
    
    private final NotificationRepository notificationRepository;
    private final EmailPort emailPort;
    private final SmsPort smsPort;
    private final ObjectMapper objectMapper;
    
    public SendNotificationUseCaseImpl(NotificationRepository notificationRepository,
                                      EmailPort emailPort, SmsPort smsPort) {
        this.notificationRepository = notificationRepository;
        this.emailPort = emailPort;
        this.smsPort = smsPort;
        this.objectMapper = new ObjectMapper();
    }
    
    @Override
    public Notification execute(SendNotificationCommand command) {
        // Create notification
        Notification notification = new Notification();
        notification.setUserId(command.getUserId());
        notification.setType(command.getType());
        notification.setChannel(command.getChannel());
        notification.setPayload(command.getPayload());
        notification.setCreatedAt(LocalDateTime.now());
        
        // Save notification
        Notification saved = notificationRepository.save(notification);
        
        // Send via appropriate channel
        try {
            if (command.getChannel() == NotificationChannel.EMAIL) {
                sendEmailNotification(command);
            } else if (command.getChannel() == NotificationChannel.SMS) {
                sendSmsNotification(command);
            }
            
            saved.markAsSent();
        } catch (Exception e) {
            log.error("Failed to send notification: {}", e.getMessage(), e);
            saved.markAsFailed(e.getMessage());
        }
        
        return notificationRepository.save(saved);
    }
    
    /**
     * Envoie une notification par email
     */
    private void sendEmailNotification(SendNotificationCommand command) {
        try {
            // Parser le payload JSON pour extraire les informations d'email
            JsonNode payload = objectMapper.readTree(command.getPayload());
            
            String to = payload.has("to") ? payload.get("to").asText() : "user@example.com";
            String subject = payload.has("subject") ? payload.get("subject").asText() : "Notification";
            String body = payload.has("body") ? payload.get("body").asText() : command.getPayload();
            
            emailPort.send(to, subject, body);
            log.info("Email notification sent successfully to: {}", to);
            
        } catch (Exception e) {
            log.error("Failed to parse email payload: {}", e.getMessage(), e);
            // Fallback: envoyer avec les valeurs par défaut
            emailPort.send("user@example.com", "Notification", command.getPayload());
        }
    }
    
    /**
     * Envoie une notification par SMS
     */
    private void sendSmsNotification(SendNotificationCommand command) {
        try {
            // Parser le payload JSON pour extraire le numéro de téléphone
            JsonNode payload = objectMapper.readTree(command.getPayload());
            
            String phoneNumber = payload.has("phone") ? payload.get("phone").asText() : "+1234567890";
            String message = payload.has("message") ? payload.get("message").asText() : command.getPayload();
            
            smsPort.send(phoneNumber, message);
            log.info("SMS notification sent successfully to: {}", phoneNumber);
            
        } catch (Exception e) {
            log.error("Failed to parse SMS payload: {}", e.getMessage(), e);
            // Fallback: envoyer avec les valeurs par défaut
            smsPort.send("+1234567890", command.getPayload());
        }
    }
}

