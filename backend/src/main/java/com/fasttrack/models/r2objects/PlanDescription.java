package com.fasttrack.models.r2objects;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class PlanDescription implements Serializable {
    private String color;
    private String title;
    private String shortDesc;
    private String desc;
    private List<PlanFeatures> features;
}
