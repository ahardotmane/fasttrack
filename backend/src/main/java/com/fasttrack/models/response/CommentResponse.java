package com.fasttrack.models.response;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class CommentResponse {
    private Integer id;
    private String comment;
    private Date time;
    private UnitUserResponse creator;
    private List<AttachmentResponse> attachments;
}
