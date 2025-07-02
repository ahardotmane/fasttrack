package com.fasttrack.models.response;

import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link com.fasttrack.entites.plan.Plan}
 */
@Value
public class PlanResponse implements Serializable {
    Integer id;
    Float price;
    String data;
}