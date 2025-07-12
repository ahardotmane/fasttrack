package com.fasttrack.exceptions.handlers;


import com.fasttrack.exceptions.GenericApplicationException;
import com.fasttrack.exceptions.MultipleErrorsException;
import com.fasttrack.models.ErrorMessage;
import com.fasttrack.utils.services.LocaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Set;

@ControllerAdvice
@RequiredArgsConstructor
public class GenericExceptionHandler {
    private final LocaleService localeService;

    @ExceptionHandler(GenericApplicationException.class)
    public ResponseEntity<ErrorMessage> globalHandler(GenericApplicationException exception)
    {
        String message = exception.getMessage()==null?"something.wrong":exception.getMessage();
        ErrorMessage errorMessage = ErrorMessage
                                        .builder()
                .message(localeService.getMessage(message))
                .subMessages(exception.getMessages())
                .code(exception.getCode())
                .cause(exception.getCause()==null?null:exception.getCause().getMessage())
                .build();
        return new ResponseEntity<>(errorMessage, HttpStatus.valueOf(errorMessage.getCode()));
    }

    @ExceptionHandler(MultipleErrorsException.class)
    public ResponseEntity<Set<String >> multipleErrorHandler(MultipleErrorsException exception)
    {
        return new ResponseEntity<>(exception.getErrors(), HttpStatus.valueOf(exception.getCode()));
    }
}
