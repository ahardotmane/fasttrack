package com.fasttrack.models.response;

import lombok.Data;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link com.fasttrack.entities.auth.Privilege}
 */
@Data
public class PrivilegeResponse implements Serializable {
    private Integer id;
    private String code;
    private String name;
}