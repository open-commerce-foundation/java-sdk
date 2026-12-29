package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public enum LocationProviderId {
    CDEK,
    RUSSIAN_POST,
    BOXBERRY,
    YANDEX,
    @JsonProperty("5POST")
    VALUE_5POST,
    DPD,
    HERMES,
    IML,
    TOP_DELIVERY,
    OZON,
    KSE,
    STRIZH,
    DL,
    PEK,
    SBL,
    MVIDEO,
    ELDORADO,
    @JsonEnumDefaultValue
    UNKNOWN_VALUE
}
