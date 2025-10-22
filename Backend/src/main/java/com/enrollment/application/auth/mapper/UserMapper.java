package com.enrollment.application.auth.mapper;

import com.enrollment.application.auth.dto.UserDto;
import com.enrollment.domain.auth.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * Mapper between User domain model and UserDto
 */
@Mapper(componentModel = "spring")
public interface UserMapper {
    
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
    
    /**
     * Convert User to UserDto
     * @param user Domain model
     * @return DTO
     */
    UserDto toDto(User user);
    
    /**
     * Convert UserDto to User
     * @param userDto DTO
     * @return Domain model
     */
    User toDomain(UserDto userDto);
}

