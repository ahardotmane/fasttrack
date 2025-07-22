package com.fasttrack.controllers.rest;

import com.fasttrack.models.response.EnumerationResponse;
import com.fasttrack.models.response.TicketCategoryResponse;
import com.fasttrack.services.ParamsService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/params")
@RequiredArgsConstructor
@Tag(name = "ParamsController")
public class ParamsController {
    private final ParamsService paramsService;

    @GetMapping("/ticket-status")
    public ResponseEntity<List<EnumerationResponse>> getTicketStatus() {
        return ResponseEntity.ok(paramsService.getTicketStatus());
    }

    @GetMapping("/ticket-categories")
    public ResponseEntity<List<TicketCategoryResponse>> getTicketCategories() {
        return ResponseEntity.ok(paramsService.getTicketCategories());
    }
}