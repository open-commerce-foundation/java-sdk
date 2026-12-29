package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ProductStockUpdateValidationErrorCode {
    REQUIRED,
    INVALID_TYPE,
    INVALID_FORMAT,
    REQUIRED_ONE_OF,
    NEGATIVE_VALUE,
    MIN_VALUE,
    MAX_VALUE,
    TOO_MANY_ITEMS,
    NOT_FOUND,
    STOREFRONT_RULE_VIOLATION,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
