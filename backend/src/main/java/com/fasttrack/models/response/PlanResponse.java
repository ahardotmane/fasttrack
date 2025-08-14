package com.fasttrack.models.response;


import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * DTO for {@link com.fasttrack.entities.plan.Plan}
 */
@Data
public class PlanResponse implements Serializable {
    private Integer id;
    private String code;
    private Float priceAdult;
    private Float priceMinor;
    private Float priceBaby;
    private List<String> airports;
}