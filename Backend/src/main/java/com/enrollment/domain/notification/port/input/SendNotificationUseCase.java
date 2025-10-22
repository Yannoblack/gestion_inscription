package com.enrollment.domain.notification.port.input;

import com.enrollment.domain.notification.model.Notification;
import com.enrollment.domain.notification.model.NotificationChannel;
import com.enrollment.domain.notification.model.NotificationType;

/**
 * Use Case: Send a notification
 */
public interface SendNotificationUseCase {
    
    Notification execute(SendNotificationCommand command);
    
    class SendNotificationCommand {
        private final Long userId;
        private final NotificationType type;
        private final NotificationChannel channel;
        private final String payload;
        
        public SendNotificationCommand(Long userId, NotificationType type, 
                                      NotificationChannel channel, String payload) {
            this.userId = userId;
            this.type = type;
            this.channel = channel;
            this.payload = payload;
        }
        
        public Long getUserId() { return userId; }
        public NotificationType getType() { return type; }
        public NotificationChannel getChannel() { return channel; }
        public String getPayload() { return payload; }
    }
}

