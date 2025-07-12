package com.fasttrack.exceptions;



import com.fasttrack.utils.enumeration.ExceptionCode;
import com.fasttrack.utils.services.LocaleService;

import java.util.Set;

public class AuthorizationFailedException extends GenericApplicationException {
    public AuthorizationFailedException(String message, ExceptionCode exceptionCode) {
        super(message, exceptionCode);
    }

    public AuthorizationFailedException(String message) {
        super(message, ExceptionCode.FORBIDDEN);
    }

    public AuthorizationFailedException() {
        this(LocaleService.getInstance().getMessage("access.denied"));
    }

    public AuthorizationFailedException(String message, Integer code, Set<String> messages) {
        super(message, code, messages);
    }

    @Override
    public boolean isAudit() {
        return false;
    }
}
