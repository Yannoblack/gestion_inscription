package com.enrollment.infrastructure.notification;

import com.enrollment.domain.notification.port.output.SmsPort;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/**
 * SMS Adapter using Twilio
 */
@Component
@Slf4j
@ConditionalOnProperty(name = "app.sms.twilio.account-sid")
public class SmsAdapter implements SmsPort {
    
    private final String fromNumber;
    
    public SmsAdapter(@Value("${app.sms.twilio.account-sid}") String accountSid,
                     @Value("${app.sms.twilio.auth-token}") String authToken,
                     @Value("${app.sms.twilio.from-number}") String fromNumber) {
        this.fromNumber = fromNumber;
        Twilio.init(accountSid, authToken);
    }
    
    @Override
    public void send(String phoneNumber, String message) {
        try {
            Message twilioMessage = Message.creator(
                    new PhoneNumber(phoneNumber),
                    new PhoneNumber(fromNumber),
                    message
            ).create();
            
            log.info("SMS sent successfully to: {}, SID: {}", phoneNumber, twilioMessage.getSid());
        } catch (Exception e) {
            log.error("Failed to send SMS to: {}", phoneNumber, e);
            throw new RuntimeException("Failed to send SMS", e);
        }
    }
}

