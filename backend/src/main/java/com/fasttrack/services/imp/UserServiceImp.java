package com.fasttrack.services.imp;

import com.fasttrack.entities.auth.Privilege;
import com.fasttrack.entities.auth.Role;
import com.fasttrack.entities.auth.User;
import com.fasttrack.exceptions.EntityNotFoundException;
import com.fasttrack.exceptions.ValidationException;
import com.fasttrack.mappers.UserMapper;
import com.fasttrack.models.JWTAuthenticationSuccess;
import com.fasttrack.models.PageDetails;
import com.fasttrack.models.request.*;
import com.fasttrack.models.response.UserProfileResponse;
import com.fasttrack.models.response.UserResponse;
import com.fasttrack.repositories.MailingListRepository;
import com.fasttrack.repositories.RoleRepository;
import com.fasttrack.repositories.UserRepository;
import com.fasttrack.services.LoggedUserService;
import com.fasttrack.services.UserService;
import com.fasttrack.utils.CollectionsUtil;
import com.fasttrack.utils.DateUtils;
import com.fasttrack.utils.HashUtils;
import com.fasttrack.utils.ServerUtils;
import com.fasttrack.utils.builders.PageableBuilder;
import com.fasttrack.utils.services.EmailService;
import com.fasttrack.utils.services.LocaleService;
import com.fasttrack.utils.variables.PredefinedRoles;
import com.fasttrack.utils.views.TemplateEngine;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.*;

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
    private final EmailService emailService;
    private final TemplateEngine templateEngine;

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this.userMapper::toResponse)
                .toList();
    }

    @Override
    public UserResponse getUser(Integer id) {
        return userMapper.toResponse(getOne(id));
    }

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        checkEmail(userRequest.getEmail(),null);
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
        checkEmail(request.getEmail(),null);
        User user = userMapper.fromRequest(request);
        user.setPassword(passwordEncoder.encode(request.getRawPassword()));
        user.setRoles(
            roleRepository.findRolesByCodes(Collections.singletonList(PredefinedRoles.USER_ROLE))
        );
        user = userRepository.save(user);
        emailService.sendEmailBCCAsync(
                user.getEmail(),
                getSignUpBody(user.getFirstName()),
                localeService.getMessage("signup.email.title")
        );
        return loggedUserService.generateJWTAuthenticationSuccess(user,httpServletRequest,getPrivileges(user));
    }

    @Override
    public UserResponse updateUser(Integer id, UpdateUserRequest request) {
        checkEmail(request.getEmail(),id);
        User user = getOne(id);
        linkRoles(user,request.getRolesIds());
        user = userMapper.partialUpdate(request,user);
        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse updateUserPassword(Integer userId, UpdatePasswordRequest request) {
        User user = getOne(userId);
        user.setPassword(passwordEncoder.encode(request.getRawPassword()));
        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public void updateUserPassword(UpdatePasswordConfirmationRequest request) {
        User user = loggedUserService.getCurrentUser();
        if(!passwordEncoder.matches(request.getOldPassword(),user.getPassword()))
            throw new ValidationException("old.password.not.match");
        user.setPassword(passwordEncoder.encode(request.getRawPassword()));
        userRepository.save(user);
    }

    @Override
    public void updateProfile(UpdateProfileRequest request) {
        User user = loggedUserService.getCurrentUser();
        checkEmail(request.getEmail(),user.getId());
        user = userMapper.partialUpdate(request,user);
        userRepository.save(user);
    }

    @Override
    public UserResponse assignRoles(Integer userId, AssignRolesRequest request) {
        User user = getOne(userId);
        linkRoles(user,request.getRoles());
        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse toggleUserStatus(Integer userId) {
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

    @Override
    public UserProfileResponse getMyProfile() {
        return userMapper.toResponseProfile(loggedUserService.getCurrentUser());
    }

    @Override
    @Transactional
    public void askResetPassword(AskResetPasswordRequest request) {
        User user = userRepository.findByEmail(request.getEmail());
        if(user!=null){
            setResetData(user);
            user = userRepository.save(user);
            emailService.sendEmailBCC(
                    request.getEmail(),
                    getResetBody(user.getResetCode()),
                    String.format(localeService.getMessage("reset.password.title"),user.getResetCode())
            );
        }
    }

    @Override
    public void resetPassword(ResetPasswordRequest request) {
        User user = userRepository.findByEmail(request.getEmail());
        if(user==null)
            throw new EntityNotFoundException("email.not.registered");
        if(!user.getResetCode().equals(request.getCode()))
            throw new ValidationException("reset.code.not.match");
        if(!DateUtils.isWithinOneHour(user.getResetCodeAt()))
            throw new ValidationException("reset.code.expired");
        user.setPassword(passwordEncoder.encode(request.getRawPassword()));
        setResetData(user);
        userRepository.save(user);
    }

    /*********************** HELP METHODS *****************/
    private void linkRoles(User user, Set<Integer> ids){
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

    private User getOne(Integer id){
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

    private void checkEmail(String email,Integer id){
        ValidationException toThrow = new ValidationException("email.already_exists");
        if(id==null){
            if(userRepository.countByEmail(email)>0)
                throw toThrow;
            return;
        }
        Integer foundId = userRepository.findIdByEmail(email);
        if(foundId!=null&&!Objects.equals(foundId, id))
            throw toThrow;
    }

    private String getResetBody(String code){
        Map<String,Object> params = new HashMap<>();
        params.put("content",localeService.getMessage("reset.password.label"));
        params.put("note",localeService.getMessage("reset.password.note"));
        params.put("resetCode",code);
        try {
            return templateEngine.renderFile("reset.html",params);
        } catch (IOException e) {
            throw new ValidationException("template.not.rendered",e);
        }
    }

    private String getSignUpBody(String firstName) {
        Map<String, Object> params = new HashMap<>();
        params.put("firstName", firstName);
        params.put("loginUrl", ServerUtils.generateFullURL("/login"));

        params.put("labelWelcomeTitle", localeService.getMessage("signup.label.welcome.title"));
        params.put("labelHello", localeService.getMessage("signup.label.hello"));
        params.put("labelWelcomeBody", localeService.getMessage("signup.label.welcome.body"));
        params.put("labelGettingStarted", localeService.getMessage("signup.label.getting.started"));
        params.put("labelLoginButton", localeService.getMessage("signup.label.login.button"));
        params.put("labelFooterNote", localeService.getMessage("signup.label.footer.note"));

        try {
            return templateEngine.renderFile("signup_welcome.html", params);
        } catch (IOException e) {
            throw new ValidationException("template.not.rendered", e);
        }
    }

    private void setResetData(User user){
        user.setResetCode(HashUtils.generate6DigitCode());
        user.setResetCodeAt(new Date());
    }
}
