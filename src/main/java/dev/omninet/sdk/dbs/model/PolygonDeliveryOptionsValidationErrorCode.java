package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum PolygonDeliveryOptionsValidationErrorCode {
    REQUIRED,
    INVALID_TYPE,
    INVALID_FORMAT,
    INVALID_ENUM,
    CONDITIONALLY_REQUIRED,
    INVALID_TIME,
    INVALID_TIME_RANGE,
    INVALID_DATE,
    INVALID_DATE_TIME,
    MIN_VALUE,
    MAX_VALUE,
    NEGATIVE_VALUE,
    INVALID_RANGE,
    TOO_MANY_ITEMS,
    NOT_FOUND,
    STOREFRONT_RULE_VIOLATION,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
