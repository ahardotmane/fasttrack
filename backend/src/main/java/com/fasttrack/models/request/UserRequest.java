package com.fasttrack.models.request;

import com.fasttrack.models.response.RoleResponse;
import com.fasttrack.models.response.UserResponse;
import lombok.Data;

import java.util.Date;
import java.util.Set;

@Data
public class UserRequest {
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String rawPassword;
    private Set<Long> rolesIds;
}
