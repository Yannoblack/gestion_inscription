package com.enrollment.infrastructure.persistence.notification.repository;

import com.enrollment.infrastructure.persistence.notification.entity.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * JPA Repository for Notification Entity
 */
@Repository
public interface JpaNotificationRepository extends JpaRepository<NotificationEntity, Long> {
    
    List<NotificationEntity> findByUserId(Long userId);
}

