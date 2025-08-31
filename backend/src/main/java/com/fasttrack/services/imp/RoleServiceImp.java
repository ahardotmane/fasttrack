package com.fasttrack.services.imp;

import com.fasttrack.entities.auth.Privilege;
import com.fasttrack.entities.auth.Role;
import com.fasttrack.exceptions.EntityNotFoundException;
import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.mappers.RoleMapper;
import com.fasttrack.models.request.RoleRequest;
import com.fasttrack.models.response.PrivilegeResponse;
import com.fasttrack.models.response.RoleResponse;
import com.fasttrack.repositories.PrivilegeRepository;
import com.fasttrack.repositories.RoleRepository;
import com.fasttrack.services.RoleService;
import com.fasttrack.utils.CollectionsUtil;
import com.fasttrack.utils.services.LocaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleServiceImp implements RoleService {
    private final RoleRepository roleRepository;
    private final PrivilegeRepository privilegeRepository;
    private final LocaleService localeService;
    private final RoleMapper roleMapper;

    @Override
    public RoleResponse createRole(RoleRequest request) {
        Role role = roleMapper.fromRequest(request);
        assignPrivileges(request,role);
        return roleMapper.toResponse(roleRepository.save(role));
    }

    @Override
    public RoleResponse updateRole(Integer id, RoleRequest request) {
        Role role = getOne(id);
        role = roleMapper.partialUpdate(request,role);
        assignPrivileges(request,role);
        return roleMapper.toResponse(roleRepository.save(role));
    }

    @Override
    public List<RoleResponse> getAllRoles() {
        return roleRepository.findAllActive().stream().map(roleMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public void deleteRole(Integer id) {
        Role role = getOne(id);
        if(Boolean.FALSE.equals(role.getTouchable()))
            throw new ValidationException("role.untouchable");
        role.setActive(false);
        roleRepository.save(role);
    }

    @Override
    public RoleResponse toggleRoleStatus(Integer id) {
        Role role = getOne(id);
        role.setActive(!role.getActive());
        return roleMapper.toResponse(roleRepository.save(role));
    }

    @Override
    public List<PrivilegeResponse> getAllPrivileges() {
        return privilegeRepository.findAll().stream().map(roleMapper::toResponse).toList();
    }

    /**************** Private Utils ****************/
    private void assignPrivileges(RoleRequest request, Role role){
        if(CollectionsUtil.isNotEmpty(request.getPrivilegeIds())){
            List<Privilege> privileges = privilegeRepository.findAllById(request.getPrivilegeIds());
            if(!CollectionsUtil.hasSameSize(privileges,request.getPrivilegeIds()))
                throw new EntityNotFoundException("privileges.missing");
            role.setPrivileges(CollectionsUtil.toSet(privileges));
        }
    }

    private Role getOne(final Integer id){
        return roleRepository.findById(id).orElseThrow(()->new EntityNotFoundException(
                String.format(localeService.getMessage("role.not.found"),id)
        ));
    }
}
