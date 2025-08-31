package com.fasttrack.models.request;

import lombok.Data;

import java.util.Set;

@Data
public class UpdateUserRequest {
    private String firstName;
    private String lastName;
    private String email;
    private Set<Integer> rolesIds;
}