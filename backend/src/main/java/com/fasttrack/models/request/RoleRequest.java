package com.fasttrack.models.request;

import lombok.*;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleRequest {
    private String code;
    private String name;
    private Boolean active;
    private Set<Integer> privilegeIds;
}