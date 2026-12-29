package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ApiErrorErrorTypeValue {
    ERROR_TYPE_UNSPECIFIED,
    ERROR_TYPE_UNAUTHORIZED,
    ERROR_TYPE_RATE_LIMIT,
    ERROR_TYPE_INTERNAL,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
