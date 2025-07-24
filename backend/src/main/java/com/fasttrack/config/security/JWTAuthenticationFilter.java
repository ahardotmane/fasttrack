package com.fasttrack.config.security;

import com.fasttrack.models.ErrorMessage;
import com.fasttrack.repositories.UserRepository;
import com.fasttrack.services.LoggedUserService;
import com.fasttrack.utils.JSONConverter;
import com.fasttrack.utils.services.LocaleService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static com.fasttrack.models.ErrorMessage.ACCOUNT_DISABLED;
import static com.fasttrack.models.ErrorMessage.LOGIN_DETAILS_WRONG;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * JWT Authentication Filter
 * @author maayache
 */
@RequiredArgsConstructor
public class JWTAuthenticationFilter extends UsernamePasswordAuthenticationFilter {
    private final AuthenticationManager authenticationManager;
    private final LoggedUserService loggedUserService;
    private final UserRepository userRepository;
    private final LocaleService localeService;

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) {
        return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(obtainUsername(request), obtainPassword(request)));
    }

    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response, AuthenticationException failed) throws IOException, ServletException {
        showErrorResponse(response,LOGIN_DETAILS_WRONG);
    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain, Authentication auth) throws IOException, ServletException {
        User foundUser = (User) auth.getPrincipal();
        List<String> roles = new ArrayList<>();
        auth.getAuthorities().forEach(a ->
                roles.add(a.getAuthority())
        );
        com.fasttrack.entities.auth.User account = this.userRepository.findByEmail(foundUser.getUsername());
        if(account==null)
        {
            showErrorResponse(response,LOGIN_DETAILS_WRONG);
            return;
        }
        if(!account.getActive()){
            showErrorResponse(response,ACCOUNT_DISABLED);
            return;
        }
        response.setContentType(APPLICATION_JSON_VALUE);
        JSONConverter.getMapper().writeValue(
                response.getOutputStream(),
                loggedUserService.generateJWTAuthenticationSuccess(account,request,roles)
        );
    }

    private void showErrorResponse(HttpServletResponse response, ErrorMessage errorMessage) throws IOException {
        response.setContentType(APPLICATION_JSON_VALUE);
        response.setStatus(errorMessage.getCode());
        ErrorMessage copy = errorMessage.copy();
        copy.setMessage(localeService.getMessage(copy.getMessage()));
        JSONConverter.getMapper().writeValue(
                response.getOutputStream(),
                copy
        );
    }
}
