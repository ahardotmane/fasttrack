package com.fasttrack.utils.services;

import com.fasttrack.models.BaseUploadModel;
import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

@RequiredArgsConstructor
@Service
public class CloudflareR2Service {
    private final S3Client s3Client;
    private final LocaleService localeService;

    public String uploadFile(BaseUploadModel upload, String bucket) {
        if(StringUtils.isEmpty(bucket))
            throw new IllegalArgumentException("Bucket cannot be empty");
        if(StringUtils.isEmpty(upload.getName()))
            throw new IllegalArgumentException("Name cannot be empty");
        if(upload.getFlow()==null)
            throw new IllegalArgumentException("Stream is empty");
        String key = "";
        if(StringUtils.isNotEmpty(upload.getPath())){
            String folder = upload.getPath();
            key+=folder;
            if(!key.startsWith("/"))
                key += "/";
        }
        key += (upload.isEnableTimestamp()?System.currentTimeMillis():"") +upload.getName();
        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(bucket)
                .key(key)
                .contentType(upload.getContentType())
                .contentLength(upload.getContentLength())
                .build();

        PutObjectResponse response = s3Client.putObject(
                putObjectRequest,
                RequestBody.fromInputStream(upload.getFlow(),upload.getContentLength())
        );
        return response.eTag();
    }
}
