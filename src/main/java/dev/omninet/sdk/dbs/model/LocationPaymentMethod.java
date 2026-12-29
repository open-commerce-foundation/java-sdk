package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum LocationPaymentMethod {
    ALREADY_PAID,
    CARD,
    CASH,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
