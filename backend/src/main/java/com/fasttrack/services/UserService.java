package com.fasttrack.services;

import com.fasttrack.models.JWTAuthenticationSuccess;
import com.fasttrack.models.PageDetails;
import com.fasttrack.models.request.*;
import com.fasttrack.models.response.UserProfileResponse;
import com.fasttrack.models.response.UserResponse;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface UserService {
    List<UserResponse> getAllUsers();
    UserResponse getUser(Integer id);
    UserResponse createUser(UserRequest userRequest);
    JWTAuthenticationSuccess signUp(SignUpRequest request, HttpServletRequest httpServletRequest);
    UserResponse updateUser(Integer userId, UpdateUserRequest request);
    UserResponse updateUserPassword(Integer userId, UpdatePasswordRequest request);
    void updateUserPassword(UpdatePasswordConfirmationRequest request);
    void updateProfile(UpdateProfileRequest request);
    UserResponse assignRoles(Integer userId, AssignRolesRequest request);
    UserResponse toggleUserStatus(Integer userId);
    PageDetails getUsers(Integer page, Integer size);
    UserProfileResponse getMyProfile();
    void askResetPassword(AskResetPasswordRequest request);
    void resetPassword(ResetPasswordRequest request);
}
