package com.fasttrack.models.response;

import com.fasttrack.utils.enumeration.BookingStatus;
import com.fasttrack.utils.enumeration.ServiceType;
import lombok.Data;
import lombok.Value;

import java.io.Serializable;
import java.util.List;

/**
 * DTO for {@link com.fasttrack.entities.booking.Booking}
 */
@Data
public class BookingResponse implements Serializable {
    private String id;
    private String airport;
    private ServiceType type;
    private Integer luggageNumber;
    private Boolean luggageAssistance;
    private List<String> flightTickets;
    private Boolean hasPet;
    private BookingStatus status;
    private String statusLabel;
    private String note;
    private String driverNote;
    private String firstname;
    private String lastname;
    private String email;
    private PhoneNumberResponse phone;
    private PrimaryPassengerResponse primaryPassenger;
    private List<PassengerResponse> passengers;
    private UserResponse creator;
    private RateResponse rate;
    private Boolean active;
}