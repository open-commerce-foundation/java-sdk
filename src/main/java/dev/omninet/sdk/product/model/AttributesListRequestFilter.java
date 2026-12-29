package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesListRequestFilter {

    @JsonProperty("attribute_ids")
    private final List<String> attributeIds;
    @JsonProperty("attribute_codes")
    private final List<String> attributeCodes;
    @JsonProperty("include_custom")
    private final Boolean includeCustom;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesListRequestFilter(@JsonProperty("attribute_ids") List<String> attributeIds,
            @JsonProperty("attribute_codes") List<String> attributeCodes,
            @JsonProperty("include_custom") Boolean includeCustom) {
        this.attributeIds = attributeIds;
        this.attributeCodes = attributeCodes;
        this.includeCustom = includeCustom;
    }

    public List<String> attributeIds() {
        return this.attributeIds;
    }

    public List<String> attributeCodes() {
        return this.attributeCodes;
    }

    public Boolean includeCustom() {
        return this.includeCustom;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesListRequestFilter)) {
            return false;
        }
        AttributesListRequestFilter other = (AttributesListRequestFilter) obj;
        return java.util.Objects.equals(this.attributeIds, other.attributeIds)
                && java.util.Objects.equals(this.attributeCodes, other.attributeCodes)
                && java.util.Objects.equals(this.includeCustom, other.includeCustom);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.attributeIds, this.attributeCodes, this.includeCustom);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesListRequestFilter[")
                .append("attributeIds=").append(this.attributeIds)
                .append(", attributeCodes=").append(this.attributeCodes)
                .append(", includeCustom=").append(this.includeCustom)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> attributeIds;
        private List<String> attributeCodes;
        private Boolean includeCustom;

        public Builder attributeIds(List<String> value) {
            this.attributeIds = value;
            return this;
        }

        public Builder attributeCodes(List<String> value) {
            this.attributeCodes = value;
            return this;
        }

        public Builder includeCustom(Boolean value) {
            this.includeCustom = value;
            return this;
        }

        public AttributesListRequestFilter build() {
            return new AttributesListRequestFilter(attributeIds, attributeCodes, includeCustom);
        }
    }
}
