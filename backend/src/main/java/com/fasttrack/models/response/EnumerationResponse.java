package com.fasttrack.models.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EnumerationResponse {
    private String name;
    private String label;
}
