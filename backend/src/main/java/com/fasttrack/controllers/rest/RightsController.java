package com.fasttrack.controllers.rest;

import com.fasttrack.holders.UserRights;
import com.fasttrack.mappers.UserMapper;
import com.fasttrack.models.response.UserDetailsResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;

@RestController
@RequestMapping("/api/rights")
@RequiredArgsConstructor
@Tag(name = "RightsController")
@SessionScope
public class RightsController {
    private final UserRights userRights;
    private final UserMapper userMapper;

    @GetMapping("/me")
    public ResponseEntity<UserDetailsResponse> getMyRights(){
        return ResponseEntity.ok(userMapper.toResponse(userRights));
    }
}
