package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum CrossBorderOrderPriceType {
    CUSTOMER_PRICE,
    CUSTOMER_FINAL_PRICE,
    MERCHANT_PRICE,
    MERCHANT_FINAL_PRICE,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
