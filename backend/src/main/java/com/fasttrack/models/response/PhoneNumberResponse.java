package com.fasttrack.models.response;

import lombok.Data;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link com.fasttrack.entities.embeddables.PhoneNumber}
 */
@Data
public class PhoneNumberResponse implements Serializable {
    private String code;
    private String phone;
}