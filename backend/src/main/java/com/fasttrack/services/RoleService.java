package com.fasttrack.services;

import com.fasttrack.models.request.RoleRequest;
import com.fasttrack.models.response.PrivilegeResponse;
import com.fasttrack.models.response.RoleResponse;

import java.util.List;

public interface RoleService {
    RoleResponse createRole(RoleRequest request);
    RoleResponse updateRole(Long id,RoleRequest request);
    List<RoleResponse> getAllRoles();
    void deleteRole(Long id);
    RoleResponse toggleRoleStatus(Long id);
    List<PrivilegeResponse> getAllPrivileges();
}
