package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ReturnReason {
    DEFECT,
    POOR_QUALITY,
    WRONG_ITEM,
    NOT_AS_DESCRIBED,
    INCOMPLETE,
    DAMAGED_IN_DELIVERY,
    CHANGED_MIND,
    SIZE_COLOR_FIT,
    SIGNS_OF_USE,
    NOT_DELIVERED,
    EXPIRY_ISSUES,
    SUSPECTED_COUNTERFEIT,
    OTHER,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
