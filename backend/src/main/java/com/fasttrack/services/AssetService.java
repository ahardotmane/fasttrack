package com.fasttrack.services;

import com.fasttrack.models.response.AssetResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface AssetService {
    AssetResponse uploadAsset(MultipartFile file);
    void deleteAsset(String key);
    byte[] getAssetContent(String key);
    List<AssetResponse> getAllAssets();
}
