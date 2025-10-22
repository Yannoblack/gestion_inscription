package com.enrollment.domain.notification.port.input;

import com.enrollment.domain.notification.model.Notification;
import java.util.List;

/**
 * Use Case: Get notifications
 */
public interface GetNotificationUseCase {
    
    Notification execute(Long notificationId);
    
    List<Notification> getByUser(Long userId);
}

