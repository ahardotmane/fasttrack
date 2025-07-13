package com.fasttrack.models.response;

import com.fasttrack.entites.auth.Role;
import lombok.Value;

import java.io.Serializable;
import java.util.Set;

/**
 * DTO for {@link Role}
 */
@Value
public class RoleResponse implements Serializable {
    Integer id;
    String code;
    String name;
    Boolean active;
    Set<PrivilegeResponse> privileges;
}