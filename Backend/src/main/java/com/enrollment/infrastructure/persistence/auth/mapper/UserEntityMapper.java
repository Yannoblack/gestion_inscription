package com.enrollment.infrastructure.persistence.auth.mapper;

import com.enrollment.domain.auth.model.User;
import com.enrollment.infrastructure.persistence.auth.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * Mapper between User domain model and UserEntity
 */
@Mapper(componentModel = "spring")
public interface UserEntityMapper {
    
    UserEntityMapper INSTANCE = Mappers.getMapper(UserEntityMapper.class);
    
    /**
     * Convert UserEntity to User domain model
     * @param entity JPA entity
     * @return Domain model
     */
    User toDomain(UserEntity entity);
    
    /**
     * Convert User domain model to UserEntity
     * @param user Domain model
     * @return JPA entity
     */
    UserEntity toEntity(User user);
}

