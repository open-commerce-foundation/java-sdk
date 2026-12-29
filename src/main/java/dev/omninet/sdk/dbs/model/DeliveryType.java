package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum DeliveryType {
    COURIER,
    PICKUP_POINT,
    CLICK_AND_COLLECT,
    EXPRESS,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
