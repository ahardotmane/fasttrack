package com.fasttrack.controllers.rest;

import com.fasttrack.models.r2objects.VersionedData;
import com.fasttrack.services.SettingsService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/settings")
@RequiredArgsConstructor
@Tag(name = "SettingsController")
public class SettingsController {
    private final SettingsService settingsService;

    @GetMapping
    public ResponseEntity<VersionedData<Map<String, Object>>> getSettings() {
        return ResponseEntity.ok(settingsService.getSettings());
    }

    @GetMapping("/public")
    public ResponseEntity<Map<String, String>> getPublicSettings() {
        return ResponseEntity.ok(settingsService.getSettingsPublic());
    }

    @PostMapping
    public ResponseEntity<VersionedData<Map<String, Object>>> saveSettings(@RequestBody VersionedData<Map<String, Object>> input) {
        return ResponseEntity.ok(settingsService.saveSettings(input));
    }
}
