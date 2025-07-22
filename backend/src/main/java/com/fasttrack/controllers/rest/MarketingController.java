package com.fasttrack.controllers.rest;

import com.fasttrack.models.WrappedUnit;
import com.fasttrack.models.request.MarketingRequest;
import com.fasttrack.services.MarketingService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/marketing")
@RequiredArgsConstructor
@Tag(name = "MarketingController")
public class MarketingController {
    private final MarketingService marketingService;

    @PostMapping("/send")
    public ResponseEntity<Void> sendMarketingMail(@RequestBody MarketingRequest request) {
        marketingService.sendMarketingMail(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/count")
    public ResponseEntity<WrappedUnit<Long>> countList(){
        return ResponseEntity.ok(WrappedUnit.of(marketingService.getMailingListNumber()));
    }
}