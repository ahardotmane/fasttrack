package com.fasttrack.models.response;

import lombok.Data;

import java.util.Date;

@Data
public class CommentResponse {
    private Integer id;
    private String comment;
    private Date time;
    private UnitUserResponse creator;
}
