package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum PolygonCoordinatesValidationErrorCode {
    REQUIRED,
    INVALID_TYPE,
    INVALID_FORMAT,
    NOT_FOUND,
    INVALID_COORDINATES,
    RING_TOO_SHORT,
    RING_NOT_CLOSED,
    POSITION_SIZE,
    INVALID_LATITUDE,
    INVALID_LONGITUDE,
    STOREFRONT_RULE_VIOLATION,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
