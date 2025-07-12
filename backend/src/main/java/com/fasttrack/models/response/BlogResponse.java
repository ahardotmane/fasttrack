package com.fasttrack.models.response;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Data
public class BlogResponse implements Serializable {
    private UUID id;
    private String title;
    private String description;
    private Date time;
    private String photoUrl;
    private List<String> tags;
    private MetaDataResponse meta;
}
