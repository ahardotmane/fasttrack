package com.fasttrack.utils.services;

import com.fasttrack.exceptions.GenericApplicationException;
import com.fasttrack.models.BaseUploadModel;
import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CloudflareR2Service {
    private final S3Client s3Client;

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
        key += (upload.isEnableTimestamp()?System.currentTimeMillis()+"_":"") +upload.getName();
        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(bucket)
                .key(key)
                .contentType(upload.getContentType())
                .contentLength(upload.getContentLength())
                .build();

        s3Client.putObject(
                putObjectRequest,
                RequestBody.fromInputStream(upload.getFlow(),upload.getContentLength())
        );
        return key;
    }

    public String uploadFile(MultipartFile file,String key,String bucketName,boolean enableTimestamp){
        try {
            return uploadFile(BaseUploadModel
                    .builder()
                    .name(file.getOriginalFilename())
                    .path(key)
                    .enableTimestamp(enableTimestamp)
                    .contentType(file.getContentType())
                    .contentLength(file.getSize())
                    .flow(file.getInputStream())
                    .build(),bucketName);
        } catch (IOException e) {
            throw new GenericApplicationException("read.file.error");
        }
    }

    public byte[] getFileContent(String bucket,String path) throws NoSuchKeyException{
        try {
            return s3Client.getObject(GetObjectRequest.builder()
                    .bucket(bucket)
                    .key(path)
                    .build()).readAllBytes();
        }
        catch (NoSuchKeyException e){
            throw e;
        }
        catch (Throwable e){
            return null;
        }
    }

    public Boolean deleteObject(String bucket,String key){
        return s3Client.deleteObject(DeleteObjectRequest
                .builder()
                .bucket(bucket)
                .key(key)
                .build()
        ).deleteMarker();
    }

    public List<String> getListObjectKeys(String bucket, String path){
        return s3Client.listObjects(ListObjectsRequest
                .builder()
                .bucket(bucket)
                .prefix(path)
                .build()
        ).contents().stream().map(S3Object::key).toList();
    }

    public List<String> getListObjectKeysDesc(String bucket, String path){
        return s3Client.listObjects(ListObjectsRequest
                .builder()
                .bucket(bucket)
                .prefix(path)
                .build()
        ).contents()
                .stream()
                .sorted(Comparator.comparingInt(e->e.lastModified().getNano()))
                .map(S3Object::key).toList();
    }

    public List<S3Object> getListObjects(String bucket, String path){
        return s3Client.listObjects(ListObjectsRequest
                .builder()
                .bucket(bucket)
                .prefix(path)
                .build()
        ).contents();
    }
}
