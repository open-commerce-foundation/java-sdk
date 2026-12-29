package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ShipmentFboDocumentType {
    PASS,
    WAYBILL,
    ACCEPTANCE_ACT,
    UPD,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
