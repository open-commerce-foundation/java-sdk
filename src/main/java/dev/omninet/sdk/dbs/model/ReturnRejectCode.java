package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ReturnRejectCode {
    NON_RETURNABLE_CATEGORY,
    USED_OR_DAMAGED_BY_BUYER,
    DEFECT_NOT_CONFIRMED,
    APPEARANCE_COMPROMISED,
    PACKAGING_OR_SEALS_COMPROMISED,
    INCOMPLETE_KIT,
    WARRANTY_EXPIRED,
    WARRANTY_TERMS_VIOLATED,
    DEVICE_ACTIVATED,
    CUSTOMER_MISSED_COURIER,
    RETURN_METHOD_NOT_APPLICABLE,
    INCORRECT_RETURN_REASON_SPECIFIED,
    OTHER,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
