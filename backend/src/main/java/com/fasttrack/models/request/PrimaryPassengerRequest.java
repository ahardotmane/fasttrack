package com.fasttrack.models.request;

import com.fasttrack.models.request.embedded.PhoneNumberRequest;
import com.fasttrack.utils.enumeration.AdultyType;
import com.fasttrack.utils.enumeration.FlightClassType;
import lombok.*;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrimaryPassengerRequest {
    private String firstname;
    private String lastname;
    private Date birthDay;
    private String email;
    private PhoneNumberRequest phone;
    private FlightClassType flightType;
    private AdultyType type;
    private Boolean hasDisability;
}