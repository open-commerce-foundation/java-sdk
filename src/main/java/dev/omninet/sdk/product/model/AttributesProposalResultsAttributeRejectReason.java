package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum AttributesProposalResultsAttributeRejectReason {
    duplicate,
    invalid_name,
    invalid_value_format,
    invalid_unit,
    category_mismatch,
    too_specific,
    prohibited,
    invalid_data,
    other,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
