package com.fasttrack.models.request;

import com.fasttrack.utils.enumeration.TicketType;
import jakarta.mail.Multipart;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
public class TicketRequest {
    private String description;
    private String title;
    private TicketType type;
    private Boolean urgent;
    private String bookingId;
    private List<MultipartFile> files;
}
