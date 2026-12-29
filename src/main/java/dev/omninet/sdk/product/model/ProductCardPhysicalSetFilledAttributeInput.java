package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalSetFilledAttributeInput {

    @JsonProperty("attribute_id")
    private final String attributeId;
    @JsonProperty("values")
    private final List<ProductCardPhysicalSetFilledAttributeValueInput> values;
    @JsonProperty("visible_to_customer")
    private final Boolean visibleToCustomer;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalSetFilledAttributeInput(@JsonProperty("attribute_id") String attributeId,
            @JsonProperty("values") List<ProductCardPhysicalSetFilledAttributeValueInput> values,
            @JsonProperty("visible_to_customer") Boolean visibleToCustomer) {
        this.attributeId = attributeId;
        this.values = values;
        this.visibleToCustomer = visibleToCustomer;
    }

    public String attributeId() {
        return this.attributeId;
    }

    public List<ProductCardPhysicalSetFilledAttributeValueInput> values() {
        return this.values;
    }

    public Boolean visibleToCustomer() {
        return this.visibleToCustomer;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalSetFilledAttributeInput)) {
            return false;
        }
        ProductCardPhysicalSetFilledAttributeInput other = (ProductCardPhysicalSetFilledAttributeInput) obj;
        return java.util.Objects.equals(this.attributeId, other.attributeId)
                && java.util.Objects.equals(this.values, other.values)
                && java.util.Objects.equals(this.visibleToCustomer, other.visibleToCustomer);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.attributeId, this.values, this.visibleToCustomer);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalSetFilledAttributeInput[")
                .append("attributeId=").append(this.attributeId)
                .append(", values=").append(this.values)
                .append(", visibleToCustomer=").append(this.visibleToCustomer)
                .append(']').toString();
    }

    public void validate() {
        if (attributeId == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetFilledAttributeInput.attributeId is required");
        }

        if (values == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetFilledAttributeInput.values is required");
        }
        if (values != null) {
            for (var item2 : values) {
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
        private List<ProductCardPhysicalSetFilledAttributeValueInput> values;
        private Boolean visibleToCustomer;

        public Builder attributeId(String value) {
            this.attributeId = value;
            return this;
        }

        public Builder values(List<ProductCardPhysicalSetFilledAttributeValueInput> value) {
            this.values = value;
            return this;
        }

        public Builder visibleToCustomer(Boolean value) {
            this.visibleToCustomer = value;
            return this;
        }

        public ProductCardPhysicalSetFilledAttributeInput build() {
            return new ProductCardPhysicalSetFilledAttributeInput(attributeId, values, visibleToCustomer);
        }
    }
}
