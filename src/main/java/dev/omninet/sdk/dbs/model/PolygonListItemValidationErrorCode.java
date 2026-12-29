package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum PolygonListItemValidationErrorCode {
    REQUIRED,
    INVALID_TYPE,
    INVALID_FORMAT,
    INVALID_ENUM,
    INVALID_COORDINATES,
    RING_TOO_SHORT,
    RING_NOT_CLOSED,
    POSITION_SIZE,
    INVALID_LATITUDE,
    INVALID_LONGITUDE,
    INVALID_RANGE,
    NEGATIVE_VALUE,
    STOREFRONT_RULE_VIOLATION,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
