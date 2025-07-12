package com.fasttrack.config.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.fasttrack.exceptions.AuthenticationFailedException;
import com.fasttrack.models.ErrorMessage;
import com.fasttrack.utils.JSONConverter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import static com.fasttrack.models.ErrorMessage.AUTHENTICATION_WRONG;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RequiredArgsConstructor
public class JWTAuthorizationFilter extends OncePerRequestFilter {
    private final SecurityParameters securityParameters;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        response.addHeader("Access-Control-Allow-Origin", "*");
        response.addHeader("Access-Control-Allow-Headers", "Origin, Accept, X-Requested-With, Content-Type, Access-Control-Request-Method, Access-Control-Request-Headers, Authorization, Wpp_custs, app_logo");
        response.addHeader("Access-Control-Expose-Headers", "Access-Control-Allow-Origin, Access-Control-Allow-Credentials, authorization");
        response.addHeader("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,PATCH");
        response.addHeader("X-Frame-Options", "ALLOW-FROM *");
        if (request.getMethod().equals("OPTIONS")) {
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            String jwtToken = request.getHeader(securityParameters.getHeader());
            if (jwtToken == null || !jwtToken.startsWith(securityParameters.getTokenPrefix())) {
                filterChain.doFilter(request, response);
                return;
            }
            try {
                JWTVerifier verifier = JWT.require(Algorithm.HMAC256(securityParameters.getSecret())).build();
                String jwt = jwtToken.substring(securityParameters.getTokenPrefix().length());
                DecodedJWT decodedJWT = verifier.verify(jwt);
                if(decodedJWT.getExpiresAt().before(new Date()))
                    throw new AuthenticationFailedException();
                String username = decodedJWT.getSubject();
                List<String> roles = decodedJWT.getClaims().get(securityParameters.getClaimName()).asList(String.class);
                Collection<GrantedAuthority> authorities = new ArrayList<>();
                roles.forEach(rn -> authorities.add(new SimpleGrantedAuthority(rn)));
                UsernamePasswordAuthenticationToken user =
                        new UsernamePasswordAuthenticationToken(username, null, authorities);
                SecurityContextHolder.getContext().setAuthentication(user);
            }
            catch(Exception e)
            {
                ErrorMessage error = AUTHENTICATION_WRONG;
                response.setStatus(error.getCode());
                response.setContentType(APPLICATION_JSON_VALUE);
                JSONConverter.getMapper().writeValue(response.getOutputStream(),error);
                return;
            }
            filterChain.doFilter(request, response);
            destroySessionSafe(request);
        }
    }

    private void destroySessionSafe(HttpServletRequest request){
        try{
            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }
        }catch (Throwable e){
            e.printStackTrace();
        }
    }

}
