package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class TemplatesGetAttribute {

    @JsonProperty("id")
    private final String id;
    @JsonProperty("disabled")
    private final Boolean disabled;
    @JsonProperty("code")
    private final String code;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("description")
    private final String description;
    @JsonProperty("value_format")
    private final TemplatesGetAttrType valueFormat;
    @JsonProperty("unit")
    private final TemplatesGetUnit unit;
    @JsonProperty("max_count")
    private final Long maxCount;
    @JsonProperty("max_length")
    private final Long maxLength;
    @JsonProperty("min_value")
    private final BigDecimal minValue;
    @JsonProperty("max_value")
    private final BigDecimal maxValue;
    @JsonProperty("dictionary_id")
    private final String dictionaryId;
    @JsonProperty("locales")
    private final List<TemplatesGetLocalizedString> locales;
    @JsonProperty("required")
    private final Boolean required;
    @JsonProperty("default_value")
    private final CommonFilledAttributeValueInput defaultValue;
    @JsonProperty("sort_order")
    private final Long sortOrder;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public TemplatesGetAttribute(@JsonProperty("id") String id,
            @JsonProperty("disabled") Boolean disabled,
            @JsonProperty("code") String code,
            @JsonProperty("name") String name,
            @JsonProperty("description") String description,
            @JsonProperty("value_format") TemplatesGetAttrType valueFormat,
            @JsonProperty("unit") TemplatesGetUnit unit,
            @JsonProperty("max_count") Long maxCount,
            @JsonProperty("max_length") Long maxLength,
            @JsonProperty("min_value") BigDecimal minValue,
            @JsonProperty("max_value") BigDecimal maxValue,
            @JsonProperty("dictionary_id") String dictionaryId,
            @JsonProperty("locales") List<TemplatesGetLocalizedString> locales,
            @JsonProperty("required") Boolean required,
            @JsonProperty("default_value") CommonFilledAttributeValueInput defaultValue,
            @JsonProperty("sort_order") Long sortOrder) {
        this.id = id;
        this.disabled = disabled;
        this.code = code;
        this.name = name;
        this.description = description;
        this.valueFormat = valueFormat;
        this.unit = unit;
        this.maxCount = maxCount;
        this.maxLength = maxLength;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.dictionaryId = dictionaryId;
        this.locales = locales;
        this.required = required;
        this.defaultValue = defaultValue;
        this.sortOrder = sortOrder;
    }

    public String id() {
        return this.id;
    }

    public Boolean disabled() {
        return this.disabled;
    }

    public String code() {
        return this.code;
    }

    public String name() {
        return this.name;
    }

    public String description() {
        return this.description;
    }

    public TemplatesGetAttrType valueFormat() {
        return this.valueFormat;
    }

    public TemplatesGetUnit unit() {
        return this.unit;
    }

    public Long maxCount() {
        return this.maxCount;
    }

    public Long maxLength() {
        return this.maxLength;
    }

    public BigDecimal minValue() {
        return this.minValue;
    }

    public BigDecimal maxValue() {
        return this.maxValue;
    }

    public String dictionaryId() {
        return this.dictionaryId;
    }

    public List<TemplatesGetLocalizedString> locales() {
        return this.locales;
    }

    public Boolean required() {
        return this.required;
    }

    public CommonFilledAttributeValueInput defaultValue() {
        return this.defaultValue;
    }

    public Long sortOrder() {
        return this.sortOrder;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplatesGetAttribute)) {
            return false;
        }
        TemplatesGetAttribute other = (TemplatesGetAttribute) obj;
        return java.util.Objects.equals(this.id, other.id)
                && java.util.Objects.equals(this.disabled, other.disabled)
                && java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.valueFormat, other.valueFormat)
                && java.util.Objects.equals(this.unit, other.unit)
                && java.util.Objects.equals(this.maxCount, other.maxCount)
                && java.util.Objects.equals(this.maxLength, other.maxLength)
                && java.util.Objects.equals(this.minValue, other.minValue)
                && java.util.Objects.equals(this.maxValue, other.maxValue)
                && java.util.Objects.equals(this.dictionaryId, other.dictionaryId)
                && java.util.Objects.equals(this.locales, other.locales)
                && java.util.Objects.equals(this.required, other.required)
                && java.util.Objects.equals(this.defaultValue, other.defaultValue)
                && java.util.Objects.equals(this.sortOrder, other.sortOrder);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.id, this.disabled, this.code, this.name, this.description,
                this.valueFormat, this.unit, this.maxCount, this.maxLength, this.minValue, this.maxValue,
                this.dictionaryId, this.locales, this.required, this.defaultValue, this.sortOrder);
    }

    @Override
    public String toString() {
        return new StringBuilder("TemplatesGetAttribute[")
                .append("id=").append(this.id)
                .append(", disabled=").append(this.disabled)
                .append(", code=").append(this.code)
                .append(", name=").append(this.name)
                .append(", description=").append(this.description)
                .append(", valueFormat=").append(this.valueFormat)
                .append(", unit=").append(this.unit)
                .append(", maxCount=").append(this.maxCount)
                .append(", maxLength=").append(this.maxLength)
                .append(", minValue=").append(this.minValue)
                .append(", maxValue=").append(this.maxValue)
                .append(", dictionaryId=").append(this.dictionaryId)
                .append(", locales=").append(this.locales)
                .append(", required=").append(this.required)
                .append(", defaultValue=").append(this.defaultValue)
                .append(", sortOrder=").append(this.sortOrder)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");
    private static final BigDecimal BOUND_1 = new BigDecimal("0");

    public void validate() {
        if (id == null) {
            throw new IllegalArgumentException("TemplatesGetAttribute.id is required");
        }

        if (code == null) {
            throw new IllegalArgumentException("TemplatesGetAttribute.code is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("TemplatesGetAttribute.name is required");
        }

        if (valueFormat == null) {
            throw new IllegalArgumentException("TemplatesGetAttribute.valueFormat is required");
        }

        if (unit != null) {
            unit.validate();
        }

        if (maxCount != null && BigDecimal.valueOf(maxCount.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("maxCount minimum 0");
        }

        if (maxLength != null && BigDecimal.valueOf(maxLength.longValue()).compareTo(BOUND_1) < 0) {
            throw new IllegalArgumentException("maxLength minimum 0");
        }

        if (locales != null) {
            for (var item2 : locales) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (required == null) {
            throw new IllegalArgumentException("TemplatesGetAttribute.required is required");
        }

        if (defaultValue != null) {
            defaultValue.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String id;
        private Boolean disabled;
        private String code;
        private String name;
        private String description;
        private TemplatesGetAttrType valueFormat;
        private TemplatesGetUnit unit;
        private Long maxCount;
        private Long maxLength;
        private BigDecimal minValue;
        private BigDecimal maxValue;
        private String dictionaryId;
        private List<TemplatesGetLocalizedString> locales;
        private Boolean required;
        private CommonFilledAttributeValueInput defaultValue;
        private Long sortOrder;

        public Builder id(String value) {
            this.id = value;
            return this;
        }

        public Builder disabled(Boolean value) {
            this.disabled = value;
            return this;
        }

        public Builder code(String value) {
            this.code = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public Builder valueFormat(TemplatesGetAttrType value) {
            this.valueFormat = value;
            return this;
        }

        public Builder unit(TemplatesGetUnit value) {
            this.unit = value;
            return this;
        }

        public Builder maxCount(Long value) {
            this.maxCount = value;
            return this;
        }

        public Builder maxLength(Long value) {
            this.maxLength = value;
            return this;
        }

        public Builder minValue(BigDecimal value) {
            this.minValue = value;
            return this;
        }

        public Builder maxValue(BigDecimal value) {
            this.maxValue = value;
            return this;
        }

        public Builder dictionaryId(String value) {
            this.dictionaryId = value;
            return this;
        }

        public Builder locales(List<TemplatesGetLocalizedString> value) {
            this.locales = value;
            return this;
        }

        public Builder required(Boolean value) {
            this.required = value;
            return this;
        }

        public Builder defaultValue(CommonFilledAttributeValueInput value) {
            this.defaultValue = value;
            return this;
        }

        public Builder sortOrder(Long value) {
            this.sortOrder = value;
            return this;
        }

        public TemplatesGetAttribute build() {
            return new TemplatesGetAttribute(id, disabled, code, name, description, valueFormat, unit,
                    maxCount, maxLength, minValue, maxValue, dictionaryId, locales, required, defaultValue,
                    sortOrder);
        }
    }
}
