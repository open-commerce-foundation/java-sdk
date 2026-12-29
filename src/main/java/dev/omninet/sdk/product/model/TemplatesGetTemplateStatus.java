package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum TemplatesGetTemplateStatus {
    draft,
    active,
    deprecated,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
