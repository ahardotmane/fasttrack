package com.fasttrack.services.imp;

import com.fasttrack.entities.auth.Privilege;
import com.fasttrack.entities.auth.Role;
import com.fasttrack.entities.auth.User;
import com.fasttrack.exceptions.EntityNotFoundException;
import com.fasttrack.mappers.UserMapper;
import com.fasttrack.models.JWTAuthenticationSuccess;
import com.fasttrack.models.PageDetails;
import com.fasttrack.models.request.AssignRolesRequest;
import com.fasttrack.models.request.SignUpRequest;
import com.fasttrack.models.request.UserRequest;
import com.fasttrack.models.response.UserResponse;
import com.fasttrack.repositories.RoleRepository;
import com.fasttrack.repositories.UserRepository;
import com.fasttrack.services.LoggedUserService;
import com.fasttrack.services.UserService;
import com.fasttrack.utils.CollectionsUtil;
import com.fasttrack.utils.builders.PageableBuilder;
import com.fasttrack.utils.services.LocaleService;
import com.fasttrack.utils.variables.PredefinedRoles;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import static java.util.Collections.emptyList;

@Service
@RequiredArgsConstructor
public class UserServiceImp implements UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final LocaleService localeService;
    private final LoggedUserService loggedUserService;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this.userMapper::toResponse)
                .toList();
    }

    @Override
    public UserResponse getUser(Long id) {
        return userMapper.toResponse(getOne(id));
    }

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        User user = userMapper.fromRequest(userRequest);
        if(CollectionsUtil.isNotEmpty(userRequest.getRolesIds()))
        {
            linkRoles(user,userRequest.getRolesIds());
        }
        user.setPassword(passwordEncoder.encode(userRequest.getRawPassword()));
        return userMapper.toResponse(
                userRepository.save(user)
        );
    }

    @Override
    public JWTAuthenticationSuccess signUp(SignUpRequest request, HttpServletRequest httpServletRequest) {
        User user = userMapper.fromRequest(request);
        user.setPassword(passwordEncoder.encode(request.getRawPassword()));
        user.setRoles(
            roleRepository.findRolesByCodes(Collections.singletonList(PredefinedRoles.USER_ROLE))
        );
        user = userRepository.save(user);
        return loggedUserService.generateJWTAuthenticationSuccess(user,httpServletRequest,getPrivileges(user));
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User user = getOne(id);
        user = userMapper.partialUpdate(request,user);
        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse assignRoles(Long userId, AssignRolesRequest request) {
        User user = getOne(userId);
        linkRoles(user,request.getRoles());
        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse toggleUserStatus(Long userId) {
        User user = getOne(userId);
        user.setActive(!user.getActive());
        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public PageDetails getUsers(Integer page, Integer size) {
        return PageDetails.fromPage(
                userRepository.findAll(
                        PageableBuilder.newBuilder()
                                .page(page)
                                .size(size)
                                .build()
                )
        );
    }

    /*********************** HELP METHODS *****************/
    private void linkRoles(User user, Set<Long> ids){
        List<Role> roles = roleRepository.findAllById(ids);
        if(!CollectionsUtil.hasSameSize(roles,ids)){
            List<Integer> excluded = roles.stream()
                    .map(Role::getId)
                    .filter(e->!ids.contains(e))
                    .toList();
            throw new EntityNotFoundException(
                    String.format(localeService.getMessage("roles.not.found"),excluded)
            );
        }
        user.setRoles(CollectionsUtil.toSet(roles));
    }

    private User getOne(Long id){
        return userRepository.findById(id).orElseThrow(()-> new EntityNotFoundException(String.format(localeService.getMessage("user.not.found"), id)));
    }

    private List<String> getPrivileges(User user){
        if(user==null) return emptyList();
        return user.roles()
                .stream()
                .flatMap(e->e.getPrivileges().stream())
                .map(Privilege::getCode)
                .toList();
    }
}
