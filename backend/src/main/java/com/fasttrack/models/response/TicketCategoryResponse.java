package com.fasttrack.models.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TicketCategoryResponse {
    private String name;
    private String label;
    private boolean bookingRequired;
}
