package com.fasttrack.mappers;

import com.fasttrack.entities.auth.Privilege;
import com.fasttrack.entities.auth.Role;
import com.fasttrack.models.request.RoleRequest;
import com.fasttrack.models.response.PrivilegeResponse;
import com.fasttrack.models.response.RoleResponse;
import org.mapstruct.*;

@Mapper(
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING
)
public interface RoleMapper {
    //Role
    RoleResponse toResponse(Role role);
    Role fromRequest(RoleRequest request);
    Role partialUpdate(RoleRequest request, @MappingTarget Role role);

    //Privilege
    PrivilegeResponse toResponse(Privilege privilege);
}
