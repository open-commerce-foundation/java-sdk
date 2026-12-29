package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ProductCardPhysicalListFireHazardClass {
    none,
    @JsonProperty("4")
    VALUE_4,
    @JsonProperty("5")
    VALUE_5,
    @JsonProperty("6")
    VALUE_6,
    @JsonProperty("7")
    VALUE_7,
    @JsonProperty("8")
    VALUE_8,
    @JsonProperty("9")
    VALUE_9,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
