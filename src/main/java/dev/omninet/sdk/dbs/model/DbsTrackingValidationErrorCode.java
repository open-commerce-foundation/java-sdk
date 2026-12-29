package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum DbsTrackingValidationErrorCode {
    REQUIRED_ONE_OF,
    INVALID_TYPE,
    TOO_MANY_ITEMS,
    NOT_FOUND,
    STATUS_NOT_ALLOWED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
