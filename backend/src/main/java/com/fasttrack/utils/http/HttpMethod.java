package com.fasttrack.utils.http;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum HttpMethod {
    GET("GET"),
    PATCH("PATCH"),
    HEAD("HEAD"),
    DELETE("DELETE"),
    POST("POST"),
    PUT("PUT");
    private final String methodName;
}
