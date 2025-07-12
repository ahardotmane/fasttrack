package com.fasttrack.models.response;

import com.fasttrack.utils.enumeration.AdultyType;
import com.fasttrack.utils.enumeration.FlightClassType;
import lombok.Data;
import lombok.Value;

import java.io.Serializable;
import java.util.Date;

/**
 * DTO for {@link com.fasttrack.entities.booking.Passenger}
 */
@Data
public class PassengerResponse implements Serializable {
    private Integer id;
    private String firstname;
    private String lastname;
    private Date birthDay;
    private FlightClassType flightType;
    private AdultyType type;
    private Boolean hasDisability;
}