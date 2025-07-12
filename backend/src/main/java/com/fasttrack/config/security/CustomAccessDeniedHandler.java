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
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Primary
@RequiredArgsConstructor
public class CustomAccessDeniedHandler implements AccessDeniedHandler {
    private final LocaleService localeService;

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        response.setStatus(ExceptionCode.FORBIDDEN.getCode());
        response.setContentType(MediaType.APPLICATION_JSON.toString());
        JSONConverter.getMapper().writeValue(
                response.getWriter(),
                ErrorMessage
                        .builder()
                        .message(localeService.getMessage("access.denied"))
                        .code(ExceptionCode.FORBIDDEN.getCode())
                        .build()
        );
    }
}
