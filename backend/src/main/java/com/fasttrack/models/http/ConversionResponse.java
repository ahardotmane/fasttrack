package com.fasttrack.models.http;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Map;

@Data
public class ConversionResponse implements Serializable {
    private String result;
    @JsonProperty("conversion_rates")
    private Map<String,Float> rates;
}
