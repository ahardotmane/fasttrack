package com.fasttrack.models.request;

import lombok.Data;

@Data
public class MarketingRequest {
    private String message;
    private String title;
    private Integer batchUnit;
    private Long timeout;
}
