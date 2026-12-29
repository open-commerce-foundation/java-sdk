package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ReturnStatusValidationErrorCode {
    REQUIRED,
    INVALID_TYPE,
    INVALID_FORMAT,
    INVALID_ENUM,
    INVALID_DATE_TIME,
    NEGATIVE_VALUE,
    MIN_VALUE,
    NOT_FOUND,
    INVALID_STATUS_TRANSITION,
    STATUS_NOT_ALLOWED,
    CONFLICT,
    STOREFRONT_RULE_VIOLATION,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
