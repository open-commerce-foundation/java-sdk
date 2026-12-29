package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionListAttributeData {

    @JsonProperty("attribute_id")
    private final String attributeId;
    @JsonProperty("attribute_name")
    private final String attributeName;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionListAttributeData(@JsonProperty("attribute_id") String attributeId,
            @JsonProperty("attribute_name") String attributeName) {
        this.attributeId = attributeId;
        this.attributeName = attributeName;
    }

    public String attributeId() {
        return this.attributeId;
    }

    public String attributeName() {
        return this.attributeName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardUnionListAttributeData)) {
            return false;
        }
        ProductCardUnionListAttributeData other = (ProductCardUnionListAttributeData) obj;
        return java.util.Objects.equals(this.attributeId, other.attributeId)
                && java.util.Objects.equals(this.attributeName, other.attributeName);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.attributeId, this.attributeName);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionListAttributeData[")
                .append("attributeId=").append(this.attributeId)
                .append(", attributeName=").append(this.attributeName)
                .append(']').toString();
    }

    public void validate() {
        if (attributeId == null) {
            throw new IllegalArgumentException("ProductCardUnionListAttributeData.attributeId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String attributeId;
        private String attributeName;

        public Builder attributeId(String value) {
            this.attributeId = value;
            return this;
        }

        public Builder attributeName(String value) {
            this.attributeName = value;
            return this;
        }

        public ProductCardUnionListAttributeData build() {
            return new ProductCardUnionListAttributeData(attributeId, attributeName);
        }
    }
}
