package com.fasttrack.utils.enumeration;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TicketStatus {
    OPEN("ticket.status.open"),
    IN_PROGRESS("ticket.status.in_progress"),
    WAITING_FOR_CUSTOMER("ticket.status.waiting_for_customer"),
    ESCALATED("ticket.status.escalated"),
    RESOLVED("ticket.status.resolved"),
    CLOSED("ticket.status.closed"),
    CANCELED("ticket.status.canceled");
    private final String label;
}