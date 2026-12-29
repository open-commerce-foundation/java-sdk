package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesListAttributeListItem {

    @JsonProperty("source")
    private final AttributesListAttrSource source;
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
    private final AttributesListAttrType valueFormat;
    @JsonProperty("unit")
    private final AttributesListUnit unit;
    @JsonProperty("dictionary_id")
    private final String dictionaryId;
    @JsonProperty("categories_count")
    private final Long categoriesCount;
    @JsonProperty("max_count")
    private final Long maxCount;
    @JsonProperty("max_length")
    private final Long maxLength;
    @JsonProperty("min_value")
    private final BigDecimal minValue;
    @JsonProperty("max_value")
    private final BigDecimal maxValue;
    @JsonProperty("locales")
    private final List<AttributesListAttributeLocalizedString> locales;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesListAttributeListItem(@JsonProperty("source") AttributesListAttrSource source,
            @JsonProperty("id") String id,
            @JsonProperty("disabled") Boolean disabled,
            @JsonProperty("code") String code,
            @JsonProperty("name") String name,
            @JsonProperty("description") String description,
            @JsonProperty("value_format") AttributesListAttrType valueFormat,
            @JsonProperty("unit") AttributesListUnit unit,
            @JsonProperty("dictionary_id") String dictionaryId,
            @JsonProperty("categories_count") Long categoriesCount,
            @JsonProperty("max_count") Long maxCount,
            @JsonProperty("max_length") Long maxLength,
            @JsonProperty("min_value") BigDecimal minValue,
            @JsonProperty("max_value") BigDecimal maxValue,
            @JsonProperty("locales") List<AttributesListAttributeLocalizedString> locales) {
        this.source = source;
        this.id = id;
        this.disabled = disabled;
        this.code = code;
        this.name = name;
        this.description = description;
        this.valueFormat = valueFormat;
        this.unit = unit;
        this.dictionaryId = dictionaryId;
        this.categoriesCount = categoriesCount;
        this.maxCount = maxCount;
        this.maxLength = maxLength;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.locales = locales;
    }

    public AttributesListAttrSource source() {
        return this.source;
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

    public AttributesListAttrType valueFormat() {
        return this.valueFormat;
    }

    public AttributesListUnit unit() {
        return this.unit;
    }

    public String dictionaryId() {
        return this.dictionaryId;
    }

    public Long categoriesCount() {
        return this.categoriesCount;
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

    public List<AttributesListAttributeLocalizedString> locales() {
        return this.locales;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesListAttributeListItem)) {
            return false;
        }
        AttributesListAttributeListItem other = (AttributesListAttributeListItem) obj;
        return java.util.Objects.equals(this.source, other.source)
                && java.util.Objects.equals(this.id, other.id)
                && java.util.Objects.equals(this.disabled, other.disabled)
                && java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.valueFormat, other.valueFormat)
                && java.util.Objects.equals(this.unit, other.unit)
                && java.util.Objects.equals(this.dictionaryId, other.dictionaryId)
                && java.util.Objects.equals(this.categoriesCount, other.categoriesCount)
                && java.util.Objects.equals(this.maxCount, other.maxCount)
                && java.util.Objects.equals(this.maxLength, other.maxLength)
                && java.util.Objects.equals(this.minValue, other.minValue)
                && java.util.Objects.equals(this.maxValue, other.maxValue)
                && java.util.Objects.equals(this.locales, other.locales);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.source, this.id, this.disabled, this.code, this.name,
                this.description, this.valueFormat, this.unit, this.dictionaryId, this.categoriesCount,
                this.maxCount, this.maxLength, this.minValue, this.maxValue, this.locales);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesListAttributeListItem[")
                .append("source=").append(this.source)
                .append(", id=").append(this.id)
                .append(", disabled=").append(this.disabled)
                .append(", code=").append(this.code)
                .append(", name=").append(this.name)
                .append(", description=").append(this.description)
                .append(", valueFormat=").append(this.valueFormat)
                .append(", unit=").append(this.unit)
                .append(", dictionaryId=").append(this.dictionaryId)
                .append(", categoriesCount=").append(this.categoriesCount)
                .append(", maxCount=").append(this.maxCount)
                .append(", maxLength=").append(this.maxLength)
                .append(", minValue=").append(this.minValue)
                .append(", maxValue=").append(this.maxValue)
                .append(", locales=").append(this.locales)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");
    private static final BigDecimal BOUND_1 = new BigDecimal("0");
    private static final BigDecimal BOUND_2 = new BigDecimal("0");

    public void validate() {
        if (source == null) {
            throw new IllegalArgumentException("AttributesListAttributeListItem.source is required");
        }

        if (id == null) {
            throw new IllegalArgumentException("AttributesListAttributeListItem.id is required");
        }

        if (code == null) {
            throw new IllegalArgumentException("AttributesListAttributeListItem.code is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("AttributesListAttributeListItem.name is required");
        }

        if (valueFormat == null) {
            throw new IllegalArgumentException("AttributesListAttributeListItem.valueFormat is required");
        }

        if (unit != null) {
            unit.validate();
        }

        if (categoriesCount != null
                && BigDecimal.valueOf(categoriesCount.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("categoriesCount minimum 0");
        }

        if (maxCount != null && BigDecimal.valueOf(maxCount.longValue()).compareTo(BOUND_1) < 0) {
            throw new IllegalArgumentException("maxCount minimum 0");
        }

        if (maxLength != null && BigDecimal.valueOf(maxLength.longValue()).compareTo(BOUND_2) < 0) {
            throw new IllegalArgumentException("maxLength minimum 0");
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

        private AttributesListAttrSource source;
        private String id;
        private Boolean disabled;
        private String code;
        private String name;
        private String description;
        private AttributesListAttrType valueFormat;
        private AttributesListUnit unit;
        private String dictionaryId;
        private Long categoriesCount;
        private Long maxCount;
        private Long maxLength;
        private BigDecimal minValue;
        private BigDecimal maxValue;
        private List<AttributesListAttributeLocalizedString> locales;

        public Builder source(AttributesListAttrSource value) {
            this.source = value;
            return this;
        }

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

        public Builder valueFormat(AttributesListAttrType value) {
            this.valueFormat = value;
            return this;
        }

        public Builder unit(AttributesListUnit value) {
            this.unit = value;
            return this;
        }

        public Builder dictionaryId(String value) {
            this.dictionaryId = value;
            return this;
        }

        public Builder categoriesCount(Long value) {
            this.categoriesCount = value;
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

        public Builder locales(List<AttributesListAttributeLocalizedString> value) {
            this.locales = value;
            return this;
        }

        public AttributesListAttributeListItem build() {
            return new AttributesListAttributeListItem(source, id, disabled, code, name, description,
                    valueFormat, unit, dictionaryId, categoriesCount, maxCount, maxLength, minValue, maxValue,
                    locales);
        }
    }
}
