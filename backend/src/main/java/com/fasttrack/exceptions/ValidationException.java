package com.fasttrack.exceptions;



import com.fasttrack.utils.enumeration.ExceptionCode;

import java.util.Set;

public class ValidationException extends GenericApplicationException {

    public ValidationException(String message, ExceptionCode exceptionCode) {
        super(message, exceptionCode);
    }

    public ValidationException(String message) {
        this(message, ExceptionCode.BAD_VALIDATION);
    }

    public ValidationException(String message,Throwable ex) {
        super(message, ExceptionCode.BAD_VALIDATION,ex);
    }

    public ValidationException(Throwable e){
        this(e.getMessage());
    }

    public ValidationException(String message, Integer code, Set<String> messages) {
        super(message, code, messages);
    }
}
