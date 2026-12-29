package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ProductCardPhysicalSetResultsProposalStatus {
    NEW,
    PROCESSING,
    FAILED,
    SUCCEEDED_PARTIALLY,
    SUCCEEDED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
