package com.madbyf.marketing.shared.audit;

/** Origin channel of an action. */
public enum AuditChannel {
    API,
    UI,
    SAGA,
    SCHEDULER,
    KAFKA,
    SECURITY,
    SETUP
}
