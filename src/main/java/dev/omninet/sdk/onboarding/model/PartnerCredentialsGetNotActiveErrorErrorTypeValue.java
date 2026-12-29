package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum PartnerCredentialsGetNotActiveErrorErrorTypeValue {
    ERROR_TYPE_BAD_REQUEST,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
