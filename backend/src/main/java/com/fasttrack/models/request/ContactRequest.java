package com.fasttrack.models.request;

import lombok.Data;

@Data
public class ContactRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String question;
    private String title;
}
