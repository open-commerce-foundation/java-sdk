package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ReportStateValue {
    DRAFT,
    IN_REVIEW_BY_STOREFRONT,
    APPROVED_BY_STOREFRONT,
    IN_REVIEW_BY_MERCHANT,
    APPROVED_BY_MERCHANT,
    DISPUTED_BY_MERCHANT,
    AGREED,
    SIGNED,
    PAYMENT_ORDER_CREATED,
    PAID,
    PAYMENT_RECEIVED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
