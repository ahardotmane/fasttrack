package com.fasttrack.models.response;

import com.fasttrack.models.response.generic.AuditResponse;
import lombok.Data;

@Data
public class RateResponse extends AuditResponse {
    private Integer id;
    private Float rate;
    private String description;
}
