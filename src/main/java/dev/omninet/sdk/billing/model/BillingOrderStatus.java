package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum BillingOrderStatus {
    NEW,
    CONFIRMED,
    PACKED,
    DELIVERING,
    READY_FOR_PICKUP,
    READY_TO_SHIP,
    SHIPPED,
    ACCEPTED_AT_WAREHOUSE,
    DELIVERED,
    CANCELLED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
