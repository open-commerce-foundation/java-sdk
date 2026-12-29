package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DictionariesGetDictionaryValue {

    @JsonProperty("value_id")
    private final String valueId;
    @JsonProperty("int_value")
    private final Long intValue;
    @JsonProperty("float_value")
    private final BigDecimal floatValue;
    @JsonProperty("unit_code")
    private final String unitCode;
    @JsonProperty("text_value")
    private final String textValue;
    @JsonProperty("media_value")
    private final String mediaValue;
    @JsonProperty("color_hex_value")
    private final String colorHexValue;
    @JsonProperty("disabled")
    private final Boolean disabled;
    @JsonProperty("sort_order")
    private final Long sortOrder;
    @JsonProperty("locales")
    private final List<DictionariesGetDictionaryValueLocale> locales;
    @JsonProperty("description")
    private final String description;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DictionariesGetDictionaryValue(@JsonProperty("value_id") String valueId,
            @JsonProperty("int_value") Long intValue,
            @JsonProperty("float_value") BigDecimal floatValue,
            @JsonProperty("unit_code") String unitCode,
            @JsonProperty("text_value") String textValue,
            @JsonProperty("media_value") String mediaValue,
            @JsonProperty("color_hex_value") String colorHexValue,
            @JsonProperty("disabled") Boolean disabled,
            @JsonProperty("sort_order") Long sortOrder,
            @JsonProperty("locales") List<DictionariesGetDictionaryValueLocale> locales,
            @JsonProperty("description") String description) {
        this.valueId = valueId;
        this.intValue = intValue;
        this.floatValue = floatValue;
        this.unitCode = unitCode;
        this.textValue = textValue;
        this.mediaValue = mediaValue;
        this.colorHexValue = colorHexValue;
        this.disabled = disabled;
        this.sortOrder = sortOrder;
        this.locales = locales;
        this.description = description;
    }

    public String valueId() {
        return this.valueId;
    }

    public Long intValue() {
        return this.intValue;
    }

    public BigDecimal floatValue() {
        return this.floatValue;
    }

    public String unitCode() {
        return this.unitCode;
    }

    public String textValue() {
        return this.textValue;
    }

    public String mediaValue() {
        return this.mediaValue;
    }

    public String colorHexValue() {
        return this.colorHexValue;
    }

    public Boolean disabled() {
        return this.disabled;
    }

    public Long sortOrder() {
        return this.sortOrder;
    }

    public List<DictionariesGetDictionaryValueLocale> locales() {
        return this.locales;
    }

    public String description() {
        return this.description;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DictionariesGetDictionaryValue)) {
            return false;
        }
        DictionariesGetDictionaryValue other = (DictionariesGetDictionaryValue) obj;
        return java.util.Objects.equals(this.valueId, other.valueId)
                && java.util.Objects.equals(this.intValue, other.intValue)
                && java.util.Objects.equals(this.floatValue, other.floatValue)
                && java.util.Objects.equals(this.unitCode, other.unitCode)
                && java.util.Objects.equals(this.textValue, other.textValue)
                && java.util.Objects.equals(this.mediaValue, other.mediaValue)
                && java.util.Objects.equals(this.colorHexValue, other.colorHexValue)
                && java.util.Objects.equals(this.disabled, other.disabled)
                && java.util.Objects.equals(this.sortOrder, other.sortOrder)
                && java.util.Objects.equals(this.locales, other.locales)
                && java.util.Objects.equals(this.description, other.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.valueId, this.intValue, this.floatValue, this.unitCode,
                this.textValue, this.mediaValue, this.colorHexValue, this.disabled, this.sortOrder,
                this.locales, this.description);
    }

    @Override
    public String toString() {
        return new StringBuilder("DictionariesGetDictionaryValue[")
                .append("valueId=").append(this.valueId)
                .append(", intValue=").append(this.intValue)
                .append(", floatValue=").append(this.floatValue)
                .append(", unitCode=").append(this.unitCode)
                .append(", textValue=").append(this.textValue)
                .append(", mediaValue=").append(this.mediaValue)
                .append(", colorHexValue=").append(this.colorHexValue)
                .append(", disabled=").append(this.disabled)
                .append(", sortOrder=").append(this.sortOrder)
                .append(", locales=").append(this.locales)
                .append(", description=").append(this.description)
                .append(']').toString();
    }

    public void validate() {
        if (valueId == null) {
            throw new IllegalArgumentException("DictionariesGetDictionaryValue.valueId is required");
        }

        if (locales != null) {
            for (var item2 : locales) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String valueId;
        private Long intValue;
        private BigDecimal floatValue;
        private String unitCode;
        private String textValue;
        private String mediaValue;
        private String colorHexValue;
        private Boolean disabled;
        private Long sortOrder;
        private List<DictionariesGetDictionaryValueLocale> locales;
        private String description;

        public Builder valueId(String value) {
            this.valueId = value;
            return this;
        }

        public Builder intValue(Long value) {
            this.intValue = value;
            return this;
        }

        public Builder floatValue(BigDecimal value) {
            this.floatValue = value;
            return this;
        }

        public Builder unitCode(String value) {
            this.unitCode = value;
            return this;
        }

        public Builder textValue(String value) {
            this.textValue = value;
            return this;
        }

        public Builder mediaValue(String value) {
            this.mediaValue = value;
            return this;
        }

        public Builder colorHexValue(String value) {
            this.colorHexValue = value;
            return this;
        }

        public Builder disabled(Boolean value) {
            this.disabled = value;
            return this;
        }

        public Builder sortOrder(Long value) {
            this.sortOrder = value;
            return this;
        }

        public Builder locales(List<DictionariesGetDictionaryValueLocale> value) {
            this.locales = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public DictionariesGetDictionaryValue build() {
            return new DictionariesGetDictionaryValue(valueId, intValue, floatValue, unitCode, textValue,
                    mediaValue, colorHexValue, disabled, sortOrder, locales, description);
        }
    }
}
