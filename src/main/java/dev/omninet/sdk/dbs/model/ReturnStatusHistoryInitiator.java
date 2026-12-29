package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ReturnStatusHistoryInitiator {
    MERCHANT,
    CLIENT,
    VITRINA,
    SYSTEM,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
