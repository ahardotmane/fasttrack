package com.fasttrack.models.response;

import com.fasttrack.utils.enumeration.BookingStatus;
import com.fasttrack.utils.enumeration.ServiceType;
import lombok.Data;

import java.util.List;

@Data
public class UnitBookingResponse {
    private String id;
    private String airport;
    private ServiceType type;
    private Integer luggageNumber;
    private Boolean luggageAssistance;
    private List<String> flightTickets;
    private Boolean hasPet;
    private BookingStatus status;
    private String statusLabel;
    private UnitUserResponse creator;
    private RateResponse rate;
    private Boolean active;
}
