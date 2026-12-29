package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum PolygonStatus {
    DRAFT,
    PENDING,
    ACTIVE,
    FAILED,
    DELETED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
