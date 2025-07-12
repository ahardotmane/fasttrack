package com.fasttrack.controllers.rest;

import com.fasttrack.models.request.BlogRequest;
import com.fasttrack.models.response.BlogResponse;
import com.fasttrack.services.BlogService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/blogs")
@RequiredArgsConstructor
@Tag(name = "BlogController")
public class BlogController {
    private final BlogService blogService;

    @PostMapping
    public ResponseEntity<BlogResponse> createBlog(@ModelAttribute BlogRequest request) {
        return ResponseEntity.ok(blogService.createBlog(request));
    }

    @PostMapping(value = "/{id}")
    public ResponseEntity<BlogResponse> updateBlog(@PathVariable UUID id, @ModelAttribute BlogRequest request) {
        return ResponseEntity.ok(blogService.updateBlog(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BlogResponse> getBlog(@PathVariable UUID id) {
        return ResponseEntity.ok(blogService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<BlogResponse>> getAllBlogs() {
        return ResponseEntity.ok(blogService.getAllBlogs());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBlog(@PathVariable UUID id) {
        blogService.deleteBlog(id);
        return ResponseEntity.noContent().build();
    }
}