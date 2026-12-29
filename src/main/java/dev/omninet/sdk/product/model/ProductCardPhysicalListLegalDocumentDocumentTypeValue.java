package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum ProductCardPhysicalListLegalDocumentDocumentTypeValue {
    declaration_of_conformity,
    certificate_of_conformity,
    certificate_of_state_registration,
    registration_certificate,
    exemption_letter,
    veterinary_accompanying_document,
    safety_data_sheet,
    other,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
