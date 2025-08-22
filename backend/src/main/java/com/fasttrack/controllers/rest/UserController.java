package com.fasttrack.controllers.rest;

import com.fasttrack.models.JWTAuthenticationSuccess;
import com.fasttrack.models.PageDetails;
import com.fasttrack.models.request.*;
import com.fasttrack.models.response.*;
import com.fasttrack.services.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "UserController")
public class UserController {
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Integer id) {
        return ResponseEntity.ok(userService.getUser(id));
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest request) {
        return ResponseEntity.ok(userService.createUser(request));
    }

    @PostMapping("/signup")
    public ResponseEntity<JWTAuthenticationSuccess> signUp(
            @RequestBody SignUpRequest request,
            HttpServletRequest httpServletRequest) {
        return ResponseEntity.ok(userService.signUp(request, httpServletRequest));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Integer userId, @RequestBody UpdateUserRequest request) {
        return ResponseEntity.ok(userService.updateUser(userId, request));
    }

    @PutMapping("/{userId}/roles")
    public ResponseEntity<UserResponse> assignRoles(@PathVariable Integer userId, @RequestBody AssignRolesRequest request) {
        return ResponseEntity.ok(userService.assignRoles(userId, request));
    }

    @PatchMapping("/{userId}/toggle-status")
    public ResponseEntity<UserResponse> toggleUserStatus(@PathVariable Integer userId) {
        return ResponseEntity.ok(userService.toggleUserStatus(userId));
    }

    @GetMapping("/paged")
    public ResponseEntity<PageDetails> getUsers(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        return ResponseEntity.ok(userService.getUsers(page, size));
    }

    @PatchMapping("/{userId}/password")
    public ResponseEntity<UserResponse> updateUserPassword(
            @PathVariable Integer userId,
            @RequestBody UpdatePasswordRequest request) {
        return ResponseEntity.ok(userService.updateUserPassword(userId, request));
    }

    @PostMapping("/password/update")
    public ResponseEntity<Void> updateUserPassword(@RequestBody UpdatePasswordConfirmationRequest request) {
        userService.updateUserPassword(request);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/profile")
    public ResponseEntity<Void> updateProfile(@RequestBody UpdateProfileRequest request) {
        userService.updateProfile(request);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/profile")
    public ResponseEntity<UserProfileResponse> getMyProfile() {
        return ResponseEntity.ok(userService.getMyProfile());
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Void> askResetPassword(@RequestBody AskResetPasswordRequest request) {
        userService.askResetPassword(request);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/reset-password")
    public ResponseEntity<Void> resetPassword(@RequestBody ResetPasswordRequest request) {
        userService.resetPassword(request);
        return ResponseEntity.ok().build();
    }
}