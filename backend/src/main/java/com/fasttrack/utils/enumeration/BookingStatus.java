package com.fasttrack.utils.enumeration;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum BookingStatus {
    PENDING_PAYMENT("booking.status.pending_payment"),
    CREATED("booking.status.created"),
    HANDLED("booking.status.handled"),
    CANCELED("booking.status.canceled");
    private final String label;
}
