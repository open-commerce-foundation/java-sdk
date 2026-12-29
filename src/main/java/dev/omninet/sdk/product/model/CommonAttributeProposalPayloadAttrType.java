package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum CommonAttributeProposalPayloadAttrType {
    string,
    @JsonProperty("int")
    VALUE_int,
    @JsonProperty("float")
    VALUE_float,
    @JsonProperty("enum")
    VALUE_enum,
    bool,
    color,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
