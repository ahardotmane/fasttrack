package com.fasttrack.models.request;

import lombok.Data;

@Data
public class UpdatePasswordConfirmationRequest {
    private String oldPassword;
    private String rawPassword;
}
