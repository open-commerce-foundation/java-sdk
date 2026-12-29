package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListFilledAttributeInput {

    @JsonProperty("attribute_id")
    private final String attributeId;
    @JsonProperty("values")
    private final List<ProductCardPhysicalListFilledAttributeValueInput> values;
    @JsonProperty("visible_to_customer")
    private final Boolean visibleToCustomer;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListFilledAttributeInput(@JsonProperty("attribute_id") String attributeId,
            @JsonProperty("values") List<ProductCardPhysicalListFilledAttributeValueInput> values,
            @JsonProperty("visible_to_customer") Boolean visibleToCustomer) {
        this.attributeId = attributeId;
        this.values = values;
        this.visibleToCustomer = visibleToCustomer;
    }

    public String attributeId() {
        return this.attributeId;
    }

    public List<ProductCardPhysicalListFilledAttributeValueInput> values() {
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
        if (!(obj instanceof ProductCardPhysicalListFilledAttributeInput)) {
            return false;
        }
        ProductCardPhysicalListFilledAttributeInput other = (ProductCardPhysicalListFilledAttributeInput) obj;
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
        return new StringBuilder("ProductCardPhysicalListFilledAttributeInput[")
                .append("attributeId=").append(this.attributeId)
                .append(", values=").append(this.values)
                .append(", visibleToCustomer=").append(this.visibleToCustomer)
                .append(']').toString();
    }

    public void validate() {
        if (attributeId == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalListFilledAttributeInput.attributeId is required");
        }

        if (values == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalListFilledAttributeInput.values is required");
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
        private List<ProductCardPhysicalListFilledAttributeValueInput> values;
        private Boolean visibleToCustomer;

        public Builder attributeId(String value) {
            this.attributeId = value;
            return this;
        }

        public Builder values(List<ProductCardPhysicalListFilledAttributeValueInput> value) {
            this.values = value;
            return this;
        }

        public Builder visibleToCustomer(Boolean value) {
            this.visibleToCustomer = value;
            return this;
        }

        public ProductCardPhysicalListFilledAttributeInput build() {
            return new ProductCardPhysicalListFilledAttributeInput(attributeId, values, visibleToCustomer);
        }
    }
}
