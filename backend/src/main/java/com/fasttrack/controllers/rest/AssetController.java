package com.fasttrack.controllers.rest;

import com.fasttrack.models.WrappedUnit;
import com.fasttrack.models.response.AssetResponse;
import com.fasttrack.services.AssetService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/assets")
@RequiredArgsConstructor
@Tag(name = "AssetController")
public class AssetController {

    private final AssetService assetService;

    @PostMapping("/upload")
    public ResponseEntity<AssetResponse> uploadAsset(@RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(assetService.uploadAsset(file));
    }

    @GetMapping
    public ResponseEntity<List<AssetResponse>> getAllAssets() {
        return ResponseEntity.ok(assetService.getAllAssets());
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAsset(@RequestParam("key") String key) {
        String decodedKey = decodeKey(key);
        assetService.deleteAsset(decodedKey);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/download")
    public ResponseEntity<byte[]> downloadFile(@RequestParam("key") String key) {
        String decodedKey = decodeKey(key);
        byte[] fileContent = assetService.getAssetContent(decodedKey);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + extractFileName(decodedKey) + "\"")
                .body(fileContent);
    }

    /******** Utils ********/
    private String decodeKey(String encodedKey) {
        try {
            return URLDecoder.decode(encodedKey, StandardCharsets.UTF_8.name());
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Invalid asset key encoding");
        }
    }

    private String extractFileName(String key) {
        if (key.contains("/")) {
            return key.substring(key.lastIndexOf('/') + 1);
        }
        return key;
    }
}
