package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum AttributesRevokeErrorCodeValue {
    not_found,
    already_reviewed,
    bad_request,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
