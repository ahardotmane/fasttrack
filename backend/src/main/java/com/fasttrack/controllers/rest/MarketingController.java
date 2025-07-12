package com.fasttrack.controllers.rest;

import com.fasttrack.models.request.MarketingRequest;
import com.fasttrack.services.MarketingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/marketing")
@RequiredArgsConstructor
public class MarketingController {
    private final MarketingService marketingService;

    @PostMapping("/send")
    public ResponseEntity<Void> sendMarketingMail(@RequestBody MarketingRequest request) {
        marketingService.sendMarketingMail(request);
        return ResponseEntity.ok().build();
    }
}