package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum DbsValidationErrorCode {
    REQUIRED,
    REQUIRED_ONE_OF,
    CONDITIONALLY_REQUIRED,
    INVALID_TYPE,
    INVALID_ENUM,
    INVALID_FORMAT,
    INVALID_DATE_TIME,
    INVALID_DATE,
    INVALID_TIME,
    INVALID_TIME_RANGE,
    INVALID_URL,
    TOO_MANY_ITEMS,
    MIN_VALUE,
    MAX_VALUE,
    NEGATIVE_VALUE,
    INVALID_RANGE,
    NOT_FOUND,
    CONFLICT,
    INVALID_STATUS_TRANSITION,
    STATUS_NOT_ALLOWED,
    INVALID_ADDRESS_FORMAT,
    INVALID_COORDINATES,
    RING_TOO_SHORT,
    RING_NOT_CLOSED,
    POSITION_SIZE,
    INVALID_LATITUDE,
    INVALID_LONGITUDE,
    SCHEMA_MISMATCH,
    STOREFRONT_RULE_VIOLATION,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
