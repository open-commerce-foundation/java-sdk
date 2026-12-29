package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ReportUpdateState {
    APPROVED_BY_MERCHANT,
    DISPUTED_BY_MERCHANT,
    PAYMENT_RECEIVED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
