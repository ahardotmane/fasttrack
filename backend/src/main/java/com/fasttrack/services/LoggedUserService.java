package com.fasttrack.services;




import com.fasttrack.entities.auth.User;
import com.fasttrack.models.JWTAuthenticationSuccess;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface LoggedUserService {
    User getCurrentUser();

    User getCurrentUserSafe();

    String getUsername();

    String getUsernameSafe();

    JWTAuthenticationSuccess generateJWTAuthenticationSuccess(User user, HttpServletRequest request, List<String> roles);
}
