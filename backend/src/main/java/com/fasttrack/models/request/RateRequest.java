package com.fasttrack.models.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.io.Serializable;

@Data
public class RateRequest implements Serializable {
    private String description;
    @Min(value = 1, message = "{rate.min}")
    @Max(value = 5, message = "{rate.max}")
    private Float rate;
    private String bookingId;
}
