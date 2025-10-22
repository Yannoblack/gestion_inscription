package com.enrollment.domain.notification.port.output;

import com.enrollment.domain.notification.model.Notification;
import java.util.List;
import java.util.Optional;

/**
 * Notification Repository Port
 */
public interface NotificationRepository {
    
    Notification save(Notification notification);
    
    Optional<Notification> findById(Long id);
    
    List<Notification> findByUserId(Long userId);
    
    void deleteById(Long id);
}

