package com.fasttrack.models;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.io.InputStream;
import java.io.Serializable;

@Getter
@Setter
@Builder
public class BaseUploadModel implements Serializable {
    protected String name;
    protected String path;
    protected String contentType;
    protected boolean enableTimestamp;
    protected InputStream flow;
    protected long contentLength;
}