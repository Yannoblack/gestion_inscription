package com.enrollment.infrastructure.persistence.notification.adapter;

import com.enrollment.domain.notification.model.Notification;
import com.enrollment.domain.notification.port.output.NotificationRepository;
import com.enrollment.infrastructure.persistence.notification.entity.NotificationEntity;
import com.enrollment.infrastructure.persistence.notification.mapper.NotificationEntityMapper;
import com.enrollment.infrastructure.persistence.notification.repository.JpaNotificationRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter implementing NotificationRepository port using JPA
 */
@Component
public class NotificationRepositoryAdapter implements NotificationRepository {
    
    private final JpaNotificationRepository jpaRepository;
    private final NotificationEntityMapper mapper;
    
    public NotificationRepositoryAdapter(JpaNotificationRepository jpaRepository,
                                        NotificationEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Notification save(Notification notification) {
        NotificationEntity entity = mapper.toEntity(notification);
        NotificationEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
    
    @Override
    public Optional<Notification> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }
    
    @Override
    public List<Notification> findByUserId(Long userId) {
        return jpaRepository.findByUserId(userId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}

