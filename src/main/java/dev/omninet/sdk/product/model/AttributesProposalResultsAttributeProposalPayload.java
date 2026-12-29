package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalResultsAttributeProposalPayload {

    @JsonProperty("attribute_id")
    private final String attributeId;
    @JsonProperty("disabled")
    private final Boolean disabled;
    @JsonProperty("source")
    private final CommonAttributeProposalPayloadAttrSource source;
    @JsonProperty("code")
    private final String code;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("description")
    private final String description;
    @JsonProperty("value_format")
    private final CommonAttributeProposalPayloadAttrType valueFormat;
    @JsonProperty("unit_code")
    private final String unitCode;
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
    private final List<CommonAttributeLocalizedString> locales;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalResultsAttributeProposalPayload(@JsonProperty("attribute_id") String attributeId,
            @JsonProperty("disabled") Boolean disabled,
            @JsonProperty("source") CommonAttributeProposalPayloadAttrSource source,
            @JsonProperty("code") String code,
            @JsonProperty("name") String name,
            @JsonProperty("description") String description,
            @JsonProperty("value_format") CommonAttributeProposalPayloadAttrType valueFormat,
            @JsonProperty("unit_code") String unitCode,
            @JsonProperty("max_count") Long maxCount,
            @JsonProperty("max_length") Long maxLength,
            @JsonProperty("min_value") BigDecimal minValue,
            @JsonProperty("max_value") BigDecimal maxValue,
            @JsonProperty("dictionary_id") String dictionaryId,
            @JsonProperty("locales") List<CommonAttributeLocalizedString> locales) {
        this.attributeId = attributeId;
        this.disabled = disabled;
        this.source = source;
        this.code = code;
        this.name = name;
        this.description = description;
        this.valueFormat = valueFormat;
        this.unitCode = unitCode;
        this.maxCount = maxCount;
        this.maxLength = maxLength;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.dictionaryId = dictionaryId;
        this.locales = locales;
    }

    public String attributeId() {
        return this.attributeId;
    }

    public Boolean disabled() {
        return this.disabled;
    }

    public CommonAttributeProposalPayloadAttrSource source() {
        return this.source;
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

    public CommonAttributeProposalPayloadAttrType valueFormat() {
        return this.valueFormat;
    }

    public String unitCode() {
        return this.unitCode;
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

    public List<CommonAttributeLocalizedString> locales() {
        return this.locales;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposalResultsAttributeProposalPayload)) {
            return false;
        }
        AttributesProposalResultsAttributeProposalPayload other = (AttributesProposalResultsAttributeProposalPayload) obj;
        return java.util.Objects.equals(this.attributeId, other.attributeId)
                && java.util.Objects.equals(this.disabled, other.disabled)
                && java.util.Objects.equals(this.source, other.source)
                && java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.valueFormat, other.valueFormat)
                && java.util.Objects.equals(this.unitCode, other.unitCode)
                && java.util.Objects.equals(this.maxCount, other.maxCount)
                && java.util.Objects.equals(this.maxLength, other.maxLength)
                && java.util.Objects.equals(this.minValue, other.minValue)
                && java.util.Objects.equals(this.maxValue, other.maxValue)
                && java.util.Objects.equals(this.dictionaryId, other.dictionaryId)
                && java.util.Objects.equals(this.locales, other.locales);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.attributeId, this.disabled, this.source, this.code, this.name,
                this.description, this.valueFormat, this.unitCode, this.maxCount, this.maxLength,
                this.minValue, this.maxValue, this.dictionaryId, this.locales);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalResultsAttributeProposalPayload[")
                .append("attributeId=").append(this.attributeId)
                .append(", disabled=").append(this.disabled)
                .append(", source=").append(this.source)
                .append(", code=").append(this.code)
                .append(", name=").append(this.name)
                .append(", description=").append(this.description)
                .append(", valueFormat=").append(this.valueFormat)
                .append(", unitCode=").append(this.unitCode)
                .append(", maxCount=").append(this.maxCount)
                .append(", maxLength=").append(this.maxLength)
                .append(", minValue=").append(this.minValue)
                .append(", maxValue=").append(this.maxValue)
                .append(", dictionaryId=").append(this.dictionaryId)
                .append(", locales=").append(this.locales)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");
    private static final BigDecimal BOUND_1 = new BigDecimal("0");

    public void validate() {
        if (source == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalResultsAttributeProposalPayload.source is required");
        }

        if (code == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalResultsAttributeProposalPayload.code is required");
        }

        if (name == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalResultsAttributeProposalPayload.name is required");
        }

        if (valueFormat == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalResultsAttributeProposalPayload.valueFormat is required");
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
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String attributeId;
        private Boolean disabled;
        private CommonAttributeProposalPayloadAttrSource source;
        private String code;
        private String name;
        private String description;
        private CommonAttributeProposalPayloadAttrType valueFormat;
        private String unitCode;
        private Long maxCount;
        private Long maxLength;
        private BigDecimal minValue;
        private BigDecimal maxValue;
        private String dictionaryId;
        private List<CommonAttributeLocalizedString> locales;

        public Builder attributeId(String value) {
            this.attributeId = value;
            return this;
        }

        public Builder disabled(Boolean value) {
            this.disabled = value;
            return this;
        }

        public Builder source(CommonAttributeProposalPayloadAttrSource value) {
            this.source = value;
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

        public Builder valueFormat(CommonAttributeProposalPayloadAttrType value) {
            this.valueFormat = value;
            return this;
        }

        public Builder unitCode(String value) {
            this.unitCode = value;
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

        public Builder locales(List<CommonAttributeLocalizedString> value) {
            this.locales = value;
            return this;
        }

        public AttributesProposalResultsAttributeProposalPayload build() {
            return new AttributesProposalResultsAttributeProposalPayload(attributeId, disabled, source, code,
                    name, description, valueFormat, unitCode, maxCount, maxLength, minValue, maxValue,
                    dictionaryId, locales);
        }
    }
}
