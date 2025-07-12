package com.fasttrack.models.r2objects;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Data
public class Blog implements Serializable {
    private UUID id;
    private String title;
    private String description;
    private Date time;
    private String photoUrl;
    private List<String> tags;
    private MetaData meta;
}