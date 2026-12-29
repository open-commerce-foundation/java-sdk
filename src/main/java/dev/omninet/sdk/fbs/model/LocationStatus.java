package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum LocationStatus {
    DRAFT,
    PENDING,
    ACTIVE,
    QUARANTINE,
    FAILED,
    ARCHIVED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
