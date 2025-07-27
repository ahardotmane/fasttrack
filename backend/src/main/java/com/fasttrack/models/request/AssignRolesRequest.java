package com.fasttrack.models.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class AssignRolesRequest implements Serializable {
    @NotEmpty(message = "{roles.empty}")
    private Set<Integer> roles;
}
