package com.fasttrack.models.response;

import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link com.fasttrack.entites.auth.Privilege}
 */
@Value
public class PrivilegeResponse implements Serializable {
    Integer id;
    String code;
    String name;
}