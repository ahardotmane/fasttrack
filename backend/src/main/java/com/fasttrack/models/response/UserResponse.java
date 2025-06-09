package com.fasttrack.models.response;

import lombok.Value;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

/**
 * DTO for {@link com.fasttrack.entites.auth.User}
 */
@Value
public class UserResponse implements Serializable {
    Date createdAt;
    Date updatedAt;
    Integer id;
    String firstName;
    String lastName;
    String username;
    String email;
    String password;
    Boolean active;
    Set<RoleResponse> roles;
    UserResponse createdBy;
    UserResponse updatedBy;
}