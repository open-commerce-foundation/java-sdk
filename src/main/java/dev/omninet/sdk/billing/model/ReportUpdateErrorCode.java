package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ReportUpdateErrorCode {
    REQUIRED,
    INVALID_TYPE,
    INVALID_ENUM,
    INVALID_FORMAT,
    NOT_FOUND,
    INVALID_STATUS_TRANSITION,
    STATUS_NOT_ALLOWED,
    STOREFRONT_RULE_VIOLATION,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
