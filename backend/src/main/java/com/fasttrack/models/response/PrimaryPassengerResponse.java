package com.fasttrack.models.response;

import com.fasttrack.utils.enumeration.AdultyType;
import com.fasttrack.utils.enumeration.FlightClassType;
import lombok.Value;

import java.io.Serializable;
import java.util.Date;

/**
 * DTO for {@link com.fasttrack.entites.booking.PrimaryPassenger}
 */
@Value
public class PrimaryPassengerResponse implements Serializable {
    Integer id;
    String firstname;
    String lastname;
    Date birthDay;
    String email;
    PhoneNumberResponse phone;
    FlightClassType flightType;
    AdultyType type;
    Boolean hasDisability;
}