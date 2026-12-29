package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum OrdersFbsOrderStatusUpdateValue {
    CONFIRMED,
    READY_TO_SHIP,
    SHIPPED,
    CANCELLED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
