package com.fasttrack.services.imp;

import com.fasttrack.exceptions.GenericApplicationException;
import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.models.response.AssetResponse;
import com.fasttrack.parameters.R2Params;
import com.fasttrack.services.AssetService;
import com.fasttrack.utils.StringUtils;
import com.fasttrack.utils.services.CloudflareR2Service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.model.S3Object;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetServiceImp implements AssetService {
    private final CloudflareR2Service cloudflareR2Service;
    private final R2Params r2Params;

    @Override
    public AssetResponse uploadAsset(MultipartFile file) {
        Long size = file.getSize();
        if(file==null||file.isEmpty())
            throw new ValidationException("file.empty.error");
        String key =  cloudflareR2Service.uploadFile(file,r2Params.getAssetsFolder(),r2Params.getBucketName(),true);
        return AssetResponse
                .builder()
                .size(size)
                .path(key)
                .name(nameFromKey(key))
                .build();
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
    public List<AssetResponse> getAllAssets() {
        return cloudflareR2Service.getListObjects(r2Params.getBucketName(),r2Params.getAssetsFolder())
                .stream()
                .map(this::fromObject)
                .toList();
    }

    /**************** Private Utils ****************/

    private AssetResponse fromObject(S3Object object){
        if(object==null) return null;
        return AssetResponse
                .builder()
                .size(object.size())
                .path(object.key())
                .name(nameFromKey(object.key()))
                .build();
    }

    private String nameFromKey(String key){
        if(StringUtils.isEmpty(key)) return "";
        return StringUtils.removeFirstPart(StringUtils.getLastPart(key,"/"),"_");
    }
}
