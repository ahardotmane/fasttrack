package com.fasttrack.models.request;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
public class BlogRequest {
    private String title;
    private String description;
    private MultipartFile photoUpload;
    private List<String> tags;
    private String metaTitle;
    private String metaDescription;
}
