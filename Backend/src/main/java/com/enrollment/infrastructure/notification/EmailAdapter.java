package com.enrollment.infrastructure.notification;

import com.enrollment.domain.notification.port.output.EmailPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

/**
 * Email Adapter using Spring Mail
 */
@Component
@Slf4j
@ConditionalOnProperty(name = "spring.mail.host")
public class EmailAdapter implements EmailPort {
    
    private final JavaMailSender mailSender;
    private final String fromEmail;
    
    public EmailAdapter(JavaMailSender mailSender, 
                       @Value("${spring.mail.username}") String fromEmail) {
        this.mailSender = mailSender;
        this.fromEmail = fromEmail;
    }
    
    @Override
    public void send(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            
            mailSender.send(message);
            log.info("Email sent successfully from {} to: {}", fromEmail, to);
        } catch (Exception e) {
            log.error("Failed to send email from {} to: {}", fromEmail, to, e);
            throw new RuntimeException("Failed to send email", e);
        }
    }
}

