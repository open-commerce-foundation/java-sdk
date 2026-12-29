package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum OrdersFbsOrderStatus {
    PENDING_KYC,
    NEW,
    CONFIRMED,
    READY_TO_SHIP,
    SHIPPED,
    ACCEPTED_AT_WAREHOUSE,
    DELIVERING,
    READY_FOR_PICKUP,
    DELIVERED,
    UNDELIVERED,
    CANCELLED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
