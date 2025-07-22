package com.fasttrack.models.response;

import lombok.Data;
import lombok.Value;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

/**
 * DTO for {@link com.fasttrack.entities.auth.User}
 */
@Data
public class UserResponse implements Serializable {
    private Date createdAt;
    private Date updatedAt;
    private Integer id;
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String password;
    private Boolean active;
    private Set<RoleResponse> roles;
    private UserResponse createdBy;
    private UserResponse updatedBy;
}