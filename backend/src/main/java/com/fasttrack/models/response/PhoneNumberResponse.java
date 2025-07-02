package com.fasttrack.models.response;

import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link com.fasttrack.entites.embeddables.PhoneNumber}
 */
@Value
public class PhoneNumberResponse implements Serializable {
    String code;
    String phone;
}