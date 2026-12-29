package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum OrderDbsStatus {
    NEW,
    CONFIRMED,
    PACKED,
    DELIVERING,
    READY_FOR_PICKUP,
    DELIVERED,
    CANCELLED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
