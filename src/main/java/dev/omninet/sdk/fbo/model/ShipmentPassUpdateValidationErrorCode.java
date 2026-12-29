package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ShipmentPassUpdateValidationErrorCode {
    NOT_FOUND,
    STATUS_NOT_ALLOWED,
    STOREFRONT_RULE_VIOLATION,
    REQUIRED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
