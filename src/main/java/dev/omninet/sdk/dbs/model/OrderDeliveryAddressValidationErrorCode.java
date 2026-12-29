package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum OrderDeliveryAddressValidationErrorCode {
    REQUIRED,
    INVALID_TYPE,
    INVALID_FORMAT,
    INVALID_ENUM,
    CONDITIONALLY_REQUIRED,
    INVALID_ADDRESS_FORMAT,
    INVALID_LATITUDE,
    INVALID_LONGITUDE,
    NOT_FOUND,
    STOREFRONT_RULE_VIOLATION,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
