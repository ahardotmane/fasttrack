package com.fasttrack.controllers.rest;

import com.fasttrack.models.response.DashboardStatisticResponse;
import com.fasttrack.services.StatisticService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/statistics")
@RequiredArgsConstructor
@Tag(name = "StatisticsController")
public class StatisticsController {
    private final StatisticService statisticService;

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardStatisticResponse> getDashboardStatistics(){
        return ResponseEntity.ok(statisticService.getDashboardStatistics());
    }
}
