package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum AttributesProposalSetTemplateLinkResultsRejectReason {
    invalid_attribute_id,
    invalid_category_id,
    prohibited,
    other,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
