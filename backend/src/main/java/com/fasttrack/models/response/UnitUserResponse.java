package com.fasttrack.models.response;

import lombok.Data;

import java.io.Serializable;

@Data
public class UnitUserResponse implements Serializable {
    private Integer id;
    private String firstName;
    private String lastName;
    private String username;
    private String email;
}
