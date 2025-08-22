package com.fasttrack.models.request;

import jakarta.mail.Multipart;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
public class CommentRequest {
    private String comment;
    private List<MultipartFile> files;
}
