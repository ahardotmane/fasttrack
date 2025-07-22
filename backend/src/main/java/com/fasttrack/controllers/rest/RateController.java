package com.fasttrack.controllers.rest;

import com.fasttrack.models.request.RateRequest;
import com.fasttrack.models.response.RateResponse;
import com.fasttrack.services.RateService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rates")
@RequiredArgsConstructor
@Tag(name = "RateController")
public class RateController {
    private final RateService rateService;

    @PostMapping
    public ResponseEntity<RateResponse> addRate(@RequestBody RateRequest request) {
        return ResponseEntity.ok(rateService.addRate(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RateResponse> updateRate(@PathVariable Integer id, @RequestBody RateRequest request) {
        return ResponseEntity.ok(rateService.updateRate(id, request));
    }

    @GetMapping()
    public ResponseEntity<List<RateResponse>> getDisplayRates() {
        return ResponseEntity.ok(rateService.getDisplayRates());
    }

    @GetMapping("/mine")
    public ResponseEntity<List<RateResponse>> getMyRates() {
        return ResponseEntity.ok(rateService.getMyRates());
    }

    @GetMapping("/admin")
    public ResponseEntity<List<RateResponse>> getAllRates() {
        return ResponseEntity.ok(rateService.getAllRates());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> hideRate(@PathVariable Integer id) {
        rateService.hideRate(id);
        return ResponseEntity.noContent().build();
    }
}
