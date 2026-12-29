package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum CommonVat {
    VAT_0,
    VAT_5,
    VAT_7,
    VAT_10,
    VAT_22,
    NO_VAT,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
