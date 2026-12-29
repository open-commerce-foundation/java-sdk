package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ProductCardsCapabilitiesSucceededPartiallyMode {
    apply_partially,
    apply_only_full_valid_batch,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
