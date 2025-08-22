package com.fasttrack.models.request;

import com.fasttrack.models.request.embedded.PhoneNumberRequest;
import com.fasttrack.utils.enumeration.BookingStatus;
import com.fasttrack.utils.enumeration.ServiceType;
import lombok.*;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingRequest {
    private String airport;
    private ServiceType type;
    private Integer luggageNumber;
    private Boolean luggageAssistance;
    private List<String> flightTickets;
    private Boolean hasPet;
    private String note;
    private String driverNote;
    private String firstname;
    private String lastname;
    private String email;
    private PhoneNumberRequest phone;
    private PrimaryPassengerRequest primaryPassengerRequest;
    private List<PassengerRequest> passengersRequest;
    private Integer planId;
    private Date date;
    private boolean acceptMarketing;
}