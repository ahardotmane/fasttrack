package com.fasttrack.models.request.embedded;

import lombok.Data;

@Data
public class PhoneNumberRequest {
    private String code;
    private String phone;
}
