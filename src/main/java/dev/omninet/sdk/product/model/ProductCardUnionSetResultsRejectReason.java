package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ProductCardUnionSetResultsRejectReason {
    duplicate,
    not_unique_by_attributes,
    sku_already_has_spu,
    sku_has_different_category_ids,
    prohibited,
    other,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
