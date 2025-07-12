package com.fasttrack.models.r2objects;

import lombok.Data;

import java.io.Serializable;

@Data
public class MetaData implements Serializable {
    private String title;
    private String description;
}
