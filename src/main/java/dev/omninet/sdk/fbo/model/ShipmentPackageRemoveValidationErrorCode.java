package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ShipmentPackageRemoveValidationErrorCode {
    NOT_FOUND,
    CONFLICT,
    STATUS_NOT_ALLOWED,
    STOREFRONT_RULE_VIOLATION,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
