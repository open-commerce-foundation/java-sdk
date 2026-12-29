package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ProductPriceUpdateValidationErrorCode {
    REQUIRED,
    INVALID_TYPE,
    INVALID_FORMAT,
    INVALID_ENUM,
    REQUIRED_ONE_OF,
    NEGATIVE_VALUE,
    MIN_VALUE,
    MAX_VALUE,
    INVALID_RANGE,
    TOO_MANY_ITEMS,
    NOT_FOUND,
    STOREFRONT_RULE_VIOLATION,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
