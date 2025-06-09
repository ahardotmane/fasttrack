package com.fasttrack.mappers;

import com.fasttrack.entites.auth.User;
import com.fasttrack.models.response.UserResponse;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    UserResponse toResponse(User user);
}