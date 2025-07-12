package com.fasttrack.models.response;

import com.fasttrack.entities.auth.Role;
import lombok.Data;
import lombok.Value;

import java.io.Serializable;
import java.util.Set;

/**
 * DTO for {@link Role}
 */
@Data
public class RoleResponse implements Serializable {
    private Integer id;
    private String code;
    private String name;
    private Boolean active;
    private Set<PrivilegeResponse> privileges;
}