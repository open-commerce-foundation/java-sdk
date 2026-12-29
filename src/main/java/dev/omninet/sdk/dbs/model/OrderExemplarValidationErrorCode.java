package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum OrderExemplarValidationErrorCode {
    REQUIRED,
    INVALID_TYPE,
    INVALID_FORMAT,
    INVALID_ENUM,
    CONDITIONALLY_REQUIRED,
    MIN_VALUE,
    NEGATIVE_VALUE,
    NOT_FOUND,
    STOREFRONT_RULE_VIOLATION,
    STATUS_NOT_ALLOWED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
