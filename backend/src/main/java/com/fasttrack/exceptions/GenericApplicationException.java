package com.fasttrack.exceptions;


import lombok.Getter;
import lombok.Setter;
import com.fasttrack.utils.enumeration.ExceptionCode;
import com.fasttrack.utils.services.LocaleService;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
public class GenericApplicationException extends RuntimeException implements Serializable {
    private final Integer code;
    private final Set<String> messages;

    public boolean isAudit(){
        return true;
    }

    public GenericApplicationException(String message, ExceptionCode exceptionCode) {
        super(message);
        this.code = exceptionCode.getCode();
        this.messages = new HashSet<>();
    }

    public GenericApplicationException(String message, Throwable ex) {
        super(message);
        this.code = 500;
        this.initCause(ex);
        this.messages = new HashSet<>();
    }

    public GenericApplicationException(String message, ExceptionCode exceptionCode,Throwable ex) {
        super(message);
        this.code = exceptionCode.getCode();
        this.initCause(ex);
        this.messages = new HashSet<>();
    }

    public GenericApplicationException()
    {
        this(LocaleService.getInstance().getMessage("something.wrong"));
    }

    public GenericApplicationException(Throwable ex)
    {
        this(LocaleService.getInstance().getMessage("something.wrong"),ex);
    }

    public GenericApplicationException(String message) {
        this(message, ExceptionCode.INTERNAL_ERROR);
    }

    public GenericApplicationException(String message, Integer code, Set<String> messages) {
        super(message);
        this.code = code;
        this.messages = messages;
    }

    @Override
    public String toString() {
        return getMessage();
    }
}
