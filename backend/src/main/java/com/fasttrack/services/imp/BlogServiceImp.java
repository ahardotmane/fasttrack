package com.fasttrack.services.imp;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasttrack.exceptions.EntityNotFoundException;
import com.fasttrack.exceptions.GenericApplicationException;
import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.mappers.BlogMapper;
import com.fasttrack.models.BaseUploadModel;
import com.fasttrack.models.r2objects.Blog;
import com.fasttrack.models.request.BlogRequest;
import com.fasttrack.models.response.BlogResponse;
import com.fasttrack.parameters.R2Params;
import com.fasttrack.services.BlogService;
import com.fasttrack.utils.CollectionsUtil;
import com.fasttrack.utils.JSONConverter;
import com.fasttrack.utils.services.CloudflareR2Service;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.model.NoSuchKeyException;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BlogServiceImp implements BlogService {
    private final CloudflareR2Service cloudflareR2Service;
    private final R2Params r2Params;
    private final BlogMapper blogMapper;
    private final Logger logger = LoggerFactory.getLogger(BlogServiceImp.class);

    @Override
    public BlogResponse createBlog(BlogRequest request) {
        Blog blog = blogMapper.fromRequest(request);
        blog.setTime(new Date());
        UUID generatedId = UUID.randomUUID();
        blog.setId(generatedId);
        if(request.getPhotoUpload()==null)
            throw new ValidationException("blog.photo.required");
        blog.setPhotoUrl(cloudflareR2Service.uploadFile(request.getPhotoUpload(),r2Params.getAssetsFolder(),r2Params.getBucketName(),true));
        String dataAsJson;
        try {
            dataAsJson = JSONConverter.stringify(blog);
        } catch (JsonProcessingException e) {
            dataAsJson = null;
            logger.error("Could not parse object VersionedData: {}",e.getMessage());
        }
        if(dataAsJson==null)
            throw new GenericApplicationException();
        byte[] data = dataAsJson.getBytes();
        BaseUploadModel post = BaseUploadModel.builder()
                .contentType("application/json")
                .contentLength(data.length)
                .name(getBlogFileName(generatedId))
                .path(r2Params.getBlogFolder())
                .flow(new ByteArrayInputStream(data))
                .build();
        cloudflareR2Service.uploadFile(post,r2Params.getBucketName());
        return getById(generatedId);
    }

    @Override
    public BlogResponse updateBlog(UUID id, BlogRequest request) {
        Blog blog = getOne(id);
        blog = blogMapper.partialUpdate(request,blog);
        if(request.getPhotoUpload()!=null)
            blog.setPhotoUrl(cloudflareR2Service.uploadFile(request.getPhotoUpload(),r2Params.getAssetsFolder(),r2Params.getBucketName(),true));
        String dataAsJson;
        try {
            dataAsJson = JSONConverter.stringify(blog);
        } catch (JsonProcessingException e) {
            dataAsJson = null;
            logger.error("Could not parse object VersionedData: {}",e.getMessage());
        }
        if(dataAsJson==null)
            throw new GenericApplicationException();
        byte[] data = dataAsJson.getBytes();
        BaseUploadModel post = BaseUploadModel.builder()
                .contentType("application/json")
                .contentLength(data.length)
                .name(getBlogFileName(blog.getId()))
                .path(r2Params.getBlogFolder())
                .flow(new ByteArrayInputStream(data))
                .build();
        cloudflareR2Service.uploadFile(post,r2Params.getBucketName());
        return getById(blog.getId());
    }

    @Override
    public BlogResponse getById(UUID id) {
        return blogMapper.toResponse(getOne(id));
    }

    @Override
    public void deleteBlog(UUID id) {
        cloudflareR2Service.deleteObject(r2Params.getBucketName(),generatePath(id));
    }

    @Override
    public List<BlogResponse> getAllBlogs() {
        return getAll(cloudflareR2Service.getListObjectKeysDesc(r2Params.getBucketName(), r2Params.getBlogFolder()))
                .stream()
                .map(blogMapper::toResponse)
                .toList();
    }

    /******************* private Utils **************/
    private String generatePath(UUID id){
        StringBuilder path = new StringBuilder(r2Params.getBlogFolder());
        path.append("/");
        path.append(getBlogFileName(id));
        return path.toString();
    }

    private String getBlogFileName(UUID id){
        StringBuilder out = new StringBuilder();
        if(id!=null)
            out.append(id).append(".json");
        return out.toString();
    }

    private Blog getOne(UUID id){
        byte[] rawData;
        try {
            rawData = cloudflareR2Service.getFileContent(r2Params.getBucketName(),generatePath(id));
        }catch (NoSuchKeyException e){
            throw new EntityNotFoundException("no.settings.found");
        }
        if(rawData==null)
            throw new GenericApplicationException();
        try {
            return JSONConverter.convertToJSON(new String(rawData, StandardCharsets.UTF_8), Blog.class);
        } catch (JsonProcessingException e) {
            throw new GenericApplicationException(e);
        }
    }

    private List<Blog> getAll(List<String> keys){
        if(CollectionsUtil.isEmpty(keys))
            return Collections.emptyList();
        List<Blog> out = new ArrayList<>();
        for(String key : keys){
            byte[] rawData;
            try {
                rawData = cloudflareR2Service.getFileContent(r2Params.getBucketName(),key);
            }catch (NoSuchKeyException e){
                throw new EntityNotFoundException("no.blog.found");
            }
            if(rawData==null)
                throw new GenericApplicationException();
            try {
                 out.add(JSONConverter.convertToJSON(new String(rawData, StandardCharsets.UTF_8), Blog.class));
            } catch (JsonProcessingException e) {
                throw new GenericApplicationException(e);
            }
        }
        return out;
    }
}
