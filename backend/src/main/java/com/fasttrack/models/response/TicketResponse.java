package com.fasttrack.models.response;

import com.fasttrack.utils.enumeration.TicketStatus;
import com.fasttrack.utils.enumeration.TicketType;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class TicketResponse {
    private String id;
    private String description;
    private String title;
    private TicketType type;
    private String typeLabel;
    private TicketStatus status;
    private String statusLabel;
    private Boolean urgent;
    private BookingResponse booking;
    private List<CommentResponse> comments;
    private Date createdAt;
    private Date updatedAt;
    private UserResponse createdBy;
    private UserResponse updatedBy;
    private List<AttachmentResponse> attachments;
}