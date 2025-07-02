package com.fasttrack.models.response;

import com.fasttrack.utils.enumeration.AdultyType;
import com.fasttrack.utils.enumeration.FlightClassType;
import lombok.Value;

import java.io.Serializable;
import java.util.Date;

/**
 * DTO for {@link com.fasttrack.entites.booking.Passenger}
 */
@Value
public class PassengerResponse implements Serializable {
    Integer id;
    String firstname;
    String lastname;
    Date birthDay;
    FlightClassType flightType;
    AdultyType type;
    Boolean hasDisability;
}