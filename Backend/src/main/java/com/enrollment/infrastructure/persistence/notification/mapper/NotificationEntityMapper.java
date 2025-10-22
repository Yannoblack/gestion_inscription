package com.enrollment.infrastructure.persistence.notification.mapper;

import com.enrollment.domain.notification.model.Notification;
import com.enrollment.infrastructure.persistence.notification.entity.NotificationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * Mapper between Notification domain model and NotificationEntity
 */
@Mapper(componentModel = "spring")
public interface NotificationEntityMapper {
    
    NotificationEntityMapper INSTANCE = Mappers.getMapper(NotificationEntityMapper.class);
    
    Notification toDomain(NotificationEntity entity);
    
    NotificationEntity toEntity(Notification domain);
}

