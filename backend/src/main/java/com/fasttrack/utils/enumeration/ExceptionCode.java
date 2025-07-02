package com.fasttrack.utils.enumeration;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum ExceptionCode {
    BAD_VALIDATION(422),
    ENTITY_NOT_FOUND(404),
    UNAUTHENTICATED(401),
    FORBIDDEN(403),
    INTERNAL_ERROR(500);

    private final int code;
}
