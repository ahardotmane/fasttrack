package com.fasttrack.config.security;

import com.fasttrack.models.ErrorMessage;
import com.fasttrack.utils.enumeration.ExceptionCode;
import com.fasttrack.utils.services.LocaleService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import com.fasttrack.utils.JSONConverter;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Primary
@RequiredArgsConstructor
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {
    private final LocaleService localeService;

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        response.setStatus(ExceptionCode.UNAUTHENTICATED.getCode());
        response.setContentType(MediaType.APPLICATION_JSON.toString());
        JSONConverter.getMapper().writeValue(
                response.getWriter(),
                ErrorMessage
                        .builder()
                        .message(localeService.getMessage("login.error"))
                        .code(ExceptionCode.UNAUTHENTICATED.getCode())
                        .build()
        );
    }
}
