package com.enrollment.application.notification.usecase;

import com.enrollment.domain.notification.model.Notification;
import com.enrollment.domain.notification.port.input.GetNotificationUseCase;
import com.enrollment.domain.notification.port.output.NotificationRepository;
import com.enrollment.domain.shared.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * Implementation of Get Notification Use Case
 */
@Service
@Transactional(readOnly = true)
public class GetNotificationUseCaseImpl implements GetNotificationUseCase {
    
    private final NotificationRepository notificationRepository;
    
    public GetNotificationUseCaseImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }
    
    @Override
    public Notification execute(Long notificationId) {
        return notificationRepository.findById(notificationId)
                .orElseThrow(() -> new NotFoundException("Notification not found"));
    }
    
    @Override
    public List<Notification> getByUser(Long userId) {
        return notificationRepository.findByUserId(userId);
    }
}

