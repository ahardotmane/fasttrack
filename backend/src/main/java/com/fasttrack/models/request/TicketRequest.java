package com.fasttrack.models.request;

import com.fasttrack.utils.enumeration.TicketType;
import lombok.Data;

@Data
public class TicketRequest {
    private String description;
    private String title;
    private TicketType type;
    private Boolean urgent;
    private String bookingId;
}
