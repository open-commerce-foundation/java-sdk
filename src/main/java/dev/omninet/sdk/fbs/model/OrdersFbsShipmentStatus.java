package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum OrdersFbsShipmentStatus {
    DRAFT,
    READY,
    IN_TRANSIT,
    ACCEPTED_AT_GATE,
    PARTIALLY_ACCEPTED,
    ACCEPTED,
    CANCELLED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
