package com.fasttrack.controllers.rest;

import com.fasttrack.holders.UserRights;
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

    @GetMapping("/me")
    public ResponseEntity<UserRights> getMyRights(){
        return ResponseEntity.ok(userRights);
    }
}
