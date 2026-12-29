package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ShipmentFboLocationCheckBasis {
    PACKAGE_TYPES,
    ITEMS,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
