package com.fasttrack.exceptions.handlers;

import com.fasttrack.models.ErrorMessage;
import com.fasttrack.utils.CollectionsUtil;
import com.fasttrack.utils.services.LocaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;


@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    private final LocaleService localeService;

    @ExceptionHandler(Throwable.class)
    public ResponseEntity<ErrorMessage> globalErrorCatch(Throwable exception) {
        ErrorMessage errorMessage = ErrorMessage
                .builder()
                .message(localeService.getMessage("something.wrong"))
                .code(500)
                .subMessages(CollectionsUtil.setOf(exception.getMessage()))
                .cause(exception.getCause()==null?null:exception.getCause().getMessage())
                .build();

        return ResponseEntity.status(errorMessage.getCode()).body(errorMessage);
    }
}
