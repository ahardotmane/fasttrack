package com.fasttrack.exceptions;



import com.fasttrack.utils.enumeration.ExceptionCode;
import com.fasttrack.utils.services.LocaleService;

import java.util.Set;


public class AuthenticationFailedException extends GenericApplicationException {
    public AuthenticationFailedException(String message, ExceptionCode exceptionCode) {
        super(message, exceptionCode);
    }

    public AuthenticationFailedException() {
        this(LocaleService.getInstance().getMessage("login.error"));
    }

    public AuthenticationFailedException(String message) {
        this(message, ExceptionCode.UNAUTHENTICATED);
    }

    public AuthenticationFailedException(String message, Integer code, Set<String> messages) {
        super(message, code, messages);
    }

    @Override
    public boolean isAudit() {
        return false;
    }
}
