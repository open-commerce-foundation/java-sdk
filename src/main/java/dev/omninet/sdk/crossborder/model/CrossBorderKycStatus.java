package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum CrossBorderKycStatus {
    CREATED,
    PROCESSING,
    REJECTED,
    PASSED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
