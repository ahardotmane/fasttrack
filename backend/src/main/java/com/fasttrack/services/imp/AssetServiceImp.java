package com.fasttrack.services.imp;

import com.fasttrack.exceptions.GenericApplicationException;
import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.parameters.R2Params;
import com.fasttrack.services.AssetService;
import com.fasttrack.utils.services.CloudflareR2Service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetServiceImp implements AssetService {
    private final CloudflareR2Service cloudflareR2Service;
    private final R2Params r2Params;

    @Override
    public String uploadAsset(MultipartFile file) {
        if(file==null||file.isEmpty())
            throw new ValidationException("file.empty.error");
        return cloudflareR2Service.uploadFile(file,r2Params.getAssetsFolder(),r2Params.getBucketName(),true);
    }

    @Override
    public void deleteAsset(String key) {
        cloudflareR2Service.deleteObject(r2Params.getBucketName(),key);
    }

    @Override
    public byte[] getAssetContent(String key) {
        return cloudflareR2Service.getFileContent(r2Params.getBucketName(),key);
    }

    @Override
    public List<String> getAllAssets() {
        return cloudflareR2Service.getListObjectKeys(r2Params.getBucketName(),r2Params.getAssetsFolder());
    }
}
