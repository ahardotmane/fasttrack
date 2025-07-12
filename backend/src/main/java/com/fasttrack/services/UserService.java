package com.fasttrack.services;

import com.fasttrack.models.JWTAuthenticationSuccess;
import com.fasttrack.models.PageDetails;
import com.fasttrack.models.request.AssignRolesRequest;
import com.fasttrack.models.request.SignUpRequest;
import com.fasttrack.models.request.UserRequest;
import com.fasttrack.models.response.UserResponse;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface UserService {
    List<UserResponse> getAllUsers();
    UserResponse getUser(Long id);
    UserResponse createUser(UserRequest userRequest);
    JWTAuthenticationSuccess signUp(SignUpRequest request, HttpServletRequest httpServletRequest);
    UserResponse updateUser(Long userId,UserRequest request);
    UserResponse assignRoles(Long userId, AssignRolesRequest request);
    UserResponse toggleUserStatus(Long userId);
    PageDetails getUsers(Integer page, Integer size);
}
