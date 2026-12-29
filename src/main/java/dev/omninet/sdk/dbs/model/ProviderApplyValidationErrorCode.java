package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ProviderApplyValidationErrorCode {
    REQUIRED,
    INVALID_TYPE,
    INVALID_FORMAT,
    INVALID_ENUM,
    STOREFRONT_RULE_VIOLATION,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
