package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ProductCardPhysicalSetResultsCardErrorErrorCodeValue {
    used_unsupported_fields,
    missing_required_fields,
    missing_required_attributes,
    field_cannot_be_changed,
    invalid_field,
    invalid_template_attributes,
    prohibited_content,
    duplicate_card,
    banned_brand,
    other,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
