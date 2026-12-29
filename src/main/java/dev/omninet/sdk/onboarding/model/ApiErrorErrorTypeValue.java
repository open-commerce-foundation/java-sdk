package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ApiErrorErrorTypeValue {
    ERROR_TYPE_UNSPECIFIED,
    ERROR_TYPE_UNAUTHORIZED,
    ERROR_TYPE_FORBIDDEN,
    ERROR_TYPE_RATE_LIMIT,
    ERROR_TYPE_INTERNAL,
    ERROR_TYPE_BAD_REQUEST,
    ERROR_TYPE_CONFLICT,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
