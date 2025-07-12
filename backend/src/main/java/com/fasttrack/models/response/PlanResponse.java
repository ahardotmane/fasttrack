package com.fasttrack.models.response;

import lombok.Data;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link com.fasttrack.entities.plan.Plan}
 */
@Data
public class PlanResponse implements Serializable {
    private Integer id;
    private Float price;
    private String data;
}