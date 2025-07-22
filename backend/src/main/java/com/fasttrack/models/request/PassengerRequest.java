package com.fasttrack.models.request;

import com.fasttrack.utils.enumeration.AdultyType;
import com.fasttrack.utils.enumeration.FlightClassType;
import lombok.*;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PassengerRequest {
    private String firstname;
    private String lastname;
    private Date birthDay;
    private FlightClassType flightType;
    private AdultyType type;
    private Boolean hasDisability;
}