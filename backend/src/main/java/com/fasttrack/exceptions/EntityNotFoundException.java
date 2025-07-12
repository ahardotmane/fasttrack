package com.fasttrack.exceptions;


import com.fasttrack.utils.enumeration.ExceptionCode;

import java.util.Set;

public class EntityNotFoundException extends GenericApplicationException {
    public EntityNotFoundException(String message, ExceptionCode exceptionCode) {
        super(message, exceptionCode);
    }

    public EntityNotFoundException(String message) {
        this(message, ExceptionCode.ENTITY_NOT_FOUND);
    }

    public EntityNotFoundException(String message, Integer code, Set<String> messages) {
        super(message, code, messages);
    }
}
