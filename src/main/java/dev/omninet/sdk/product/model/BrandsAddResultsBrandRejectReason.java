package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum BrandsAddResultsBrandRejectReason {
    duplicate,
    no_trademark,
    invalid_name,
    invalid_slug,
    invalid_data,
    prohibited,
    other,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
