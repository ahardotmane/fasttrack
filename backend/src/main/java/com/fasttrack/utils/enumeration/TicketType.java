package com.fasttrack.utils.enumeration;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TicketType {
    PAYMENT_FAILURE("support.fastlane.payment_failure",true),
    ACCOUNT_ACCESS_BLOCKED("support.fastlane.account_access_blocked",false),
    SERVICE_UNAVAILABLE("support.fastlane.service_unavailable",false),
    ORDER_NOT_PROCESSING("support.fastlane.order_not_processing",true),
    BILLING_ISSUE("support.fastlane.billing_issue",true),
    DATA_LOSS("support.fastlane.data_loss",false),
    CORE_SERVICE_DELAY("support.fastlane.core_service_delay",true),
    HIGH_LATENCY("support.fastlane.high_latency",true),
    FEATURE_MALFUNCTION("support.fastlane.feature_malfunction",false),
    ACCOUNT_COMPROMISED("support.fastlane.account_compromised",false),
    SLA_ESCALATION("support.fastlane.sla_escalation",true);
    private final String label;
    private final boolean bookingRequired;
}
