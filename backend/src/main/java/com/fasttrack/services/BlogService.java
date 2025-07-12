package com.fasttrack.services;

import com.fasttrack.models.request.BlogRequest;
import com.fasttrack.models.response.BlogResponse;

import java.util.List;
import java.util.UUID;

public interface BlogService {
    BlogResponse createBlog(BlogRequest request);
    BlogResponse updateBlog(UUID id,BlogRequest request);
    BlogResponse getById(UUID id);
    void deleteBlog(UUID id);
    List<BlogResponse> getAllBlogs();
}
