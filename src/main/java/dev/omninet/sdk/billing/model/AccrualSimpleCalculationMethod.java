package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum AccrualSimpleCalculationMethod {
    PERCENT,
    FIXED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
