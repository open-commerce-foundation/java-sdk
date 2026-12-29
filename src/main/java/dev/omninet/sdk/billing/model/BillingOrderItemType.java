package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum BillingOrderItemType {
    PRODUCT,
    SERVICE,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
