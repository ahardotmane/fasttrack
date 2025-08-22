package com.fasttrack.models.request;

import lombok.Data;

@Data
public class ResetPasswordRequest {
    private String code;
    private String email;
    private String rawPassword;
}
