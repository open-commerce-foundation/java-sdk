package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum LocationMutationValidationErrorCode {
    REQUIRED,
    INVALID_TYPE,
    INVALID_FORMAT,
    INVALID_ENUM,
    REQUIRED_ONE_OF,
    CONDITIONALLY_REQUIRED,
    INVALID_TIME,
    INVALID_TIME_RANGE,
    INVALID_ADDRESS_FORMAT,
    INVALID_LATITUDE,
    INVALID_LONGITUDE,
    SCHEMA_MISMATCH,
    MIN_VALUE,
    MAX_VALUE,
    NEGATIVE_VALUE,
    TOO_MANY_ITEMS,
    NOT_FOUND,
    CONFLICT,
    STOREFRONT_RULE_VIOLATION,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
