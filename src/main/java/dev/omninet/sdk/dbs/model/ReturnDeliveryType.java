package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ReturnDeliveryType {
    COURIER,
    PICKUP_POINT,
    RUSSIAN_POST,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
