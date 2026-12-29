package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum PartnerCredentialsGetAlreadyIssuedErrorCodeValue {
    TOKEN_ALREADY_ISSUED,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
