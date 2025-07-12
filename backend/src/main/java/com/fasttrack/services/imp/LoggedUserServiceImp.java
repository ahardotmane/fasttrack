package com.fasttrack.services.imp;


import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.fasttrack.config.security.SecurityParameters;
import com.fasttrack.entities.auth.User;
import com.fasttrack.exceptions.AuthenticationFailedException;
import com.fasttrack.models.JWTAuthenticationSuccess;
import com.fasttrack.repositories.UserRepository;
import com.fasttrack.services.LoggedUserService;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;


import java.util.Date;
import java.util.List;


@Service
@RequiredArgsConstructor
public class LoggedUserServiceImp implements LoggedUserService {
    private final UserRepository userRepository;
    private final SecurityParameters SECURITY_CONSTANT;

    @Getter
    private static LoggedUserService instance;

    @PostConstruct
    private void registerInstance() {
        instance = this;
    }

    @Override
    public User getCurrentUser() {
        String username = getUsername();
        User user = userRepository.findByUsername(username);
        if(user==null)
            throw new AuthenticationFailedException();
        return user;
    }

    @Override
    public User getCurrentUserSafe() {
        try
        {
            String username = getUsername();
            return userRepository.findByUsername(username);
        }catch (Throwable e)
        {
            return null;
        }
    }

    @Override
    public String getUsername() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = null;
        if(principal==null) return null;
        if (principal instanceof UserDetails)
            username = ((UserDetails)principal).getUsername();
        else if(principal!=null)
            username = principal.toString();
        return username;
    }

    @Override
    public String getUsernameSafe() {
        try {
            return getUsername();
        }catch (Throwable e){
            return null;
        }
    }

    @Override
    public JWTAuthenticationSuccess generateJWTAuthenticationSuccess(User user, HttpServletRequest request, List<String> roles) {
        Date expiredAt = new Date(System.currentTimeMillis() + SECURITY_CONSTANT.getExpirationTime());
        String jwtToken = JWT.create()
                .withIssuer(request.getRequestURI())
                .withSubject(user.getUsername())
                .withArrayClaim(SECURITY_CONSTANT.getClaimName(), roles.toArray(new String[roles.size()]))
                .withExpiresAt(expiredAt)
                .sign(Algorithm.HMAC256(SECURITY_CONSTANT.getSecret()));
        return new JWTAuthenticationSuccess(
                SECURITY_CONSTANT.getHeader(),
                SECURITY_CONSTANT.getTokenPrefix(),
                jwtToken,
                user.getEmail(),
                expiredAt
        );
    }
}
