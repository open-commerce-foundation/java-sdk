package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ReturnStatus {
    NEW,
    PENDING,
    NEEDS_INFO,
    REJECT_PENDING,
    PARTIAL_REFUND,
    DELIVERY_APPROVED,
    DELIVERING,
    DELIVERED,
    APPROVED,
    MONEY_RETURNED_BY_MERCHANT,
    REJECT_REFUND,
    DELIVERY_TO_CLIENT,
    DELIVERED_TO_CLIENT,
    CANCELLED,
    CLOSED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
