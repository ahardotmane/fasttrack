package com.fasttrack.models.response;

import lombok.Data;

import java.io.Serializable;

@Data
public class AttachmentResponse implements Serializable {
    private Integer id;
    private String link;
    private String name;
}
