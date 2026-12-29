package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum OrdersFbsShipmentLabelSize {
    SIZE_58x40,
    SIZE_58x30,
    SIZE_100x150,
    SIZE_A4,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
