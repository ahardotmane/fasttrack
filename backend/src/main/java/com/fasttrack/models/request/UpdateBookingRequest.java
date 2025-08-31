package com.fasttrack.models.request;

import com.fasttrack.utils.enumeration.BookingStatus;
import com.fasttrack.utils.enumeration.ServiceType;
import lombok.Data;

@Data
public class UpdateBookingRequest {
    private ServiceType type;
    private BookingStatus status;
    private Boolean active;
    private String firstname;
    private String lastname;
    private String email;
}
