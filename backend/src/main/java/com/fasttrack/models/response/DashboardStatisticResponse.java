package com.fasttrack.models.response;

import com.fasttrack.models.LabelValue;
import lombok.Data;

import java.time.Month;
import java.util.Map;

@Data
public class DashboardStatisticResponse {
    private Map<String, LabelValue<Long>> statuses;
    private Map<Month,Long> year;
    private Map<String,Long> users;
    private Map<String,LabelValue<Long>> tickets;
    private Map<String,Long> plans;
}
