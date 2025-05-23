package com.fasttrack.utils.enumeration;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ServiceType {
    ARRIVAL,
    DEPARTURE,
    CONNECTION;
}
