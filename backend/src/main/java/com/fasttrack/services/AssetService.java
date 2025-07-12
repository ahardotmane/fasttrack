package com.fasttrack.services;

import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface AssetService {
    String uploadAsset(MultipartFile file);
    void deleteAsset(String key);
    byte[] getAssetContent(String key);
    List<String> getAllAssets();
}
