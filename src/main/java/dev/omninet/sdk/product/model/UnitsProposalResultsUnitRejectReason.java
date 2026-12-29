package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum UnitsProposalResultsUnitRejectReason {
    duplicate,
    invalid_code,
    invalid_quantity,
    invalid_factor,
    other,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
