package com.fasttrack.models.response;

import com.fasttrack.utils.enumeration.BookingStatus;
import com.fasttrack.utils.enumeration.ServiceType;
import lombok.Value;

import java.io.Serializable;
import java.util.List;

/**
 * DTO for {@link com.fasttrack.entites.booking.Booking}
 */
@Value
public class BookingResponse implements Serializable {
    Integer id;
    String airport;
    ServiceType type;
    Integer luggageNumber;
    Boolean luggageAssistance;
    List<List<String>> flightTickets;
    Boolean hasPet;
    BookingStatus status;
    String note;
    String driverNote;
    String firstname;
    String lastname;
    String email;
    PhoneNumberResponse phone;
    PrimaryPassengerResponse primaryPassenger;
    List<PassengerResponse> passengers;
    UserResponse creator;
    Boolean active;
}