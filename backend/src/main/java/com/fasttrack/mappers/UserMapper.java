package com.fasttrack.mappers;

import com.fasttrack.entities.auth.User;
import com.fasttrack.holders.UserRights;
import com.fasttrack.models.request.SignUpRequest;
import com.fasttrack.models.request.UpdateProfileRequest;
import com.fasttrack.models.request.UpdateUserRequest;
import com.fasttrack.models.request.UserRequest;
import com.fasttrack.models.response.UserDetailsResponse;
import com.fasttrack.models.response.UserProfileResponse;
import com.fasttrack.models.response.UserResponse;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    UserResponse toResponse(User user);
    User fromRequest(UserRequest request);
    User fromRequest(SignUpRequest request);
    User partialUpdate(UserRequest request,@MappingTarget User user);
    User partialUpdate(UpdateUserRequest request,@MappingTarget User user);
    User partialUpdate(UpdateProfileRequest request, @MappingTarget User user);
    UserProfileResponse toResponseProfile(User user);
    UserDetailsResponse toResponse(UserRights userRight);
}