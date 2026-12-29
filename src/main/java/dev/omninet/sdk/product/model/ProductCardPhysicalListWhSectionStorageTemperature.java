package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListWhSectionStorageTemperature {

    @JsonProperty("min")
    private final BigDecimal min;
    @JsonProperty("max")
    private final BigDecimal max;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListWhSectionStorageTemperature(@JsonProperty("min") BigDecimal min,
            @JsonProperty("max") BigDecimal max) {
        this.min = min;
        this.max = max;
    }

    public BigDecimal min() {
        return this.min;
    }

    public BigDecimal max() {
        return this.max;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalListWhSectionStorageTemperature)) {
            return false;
        }
        ProductCardPhysicalListWhSectionStorageTemperature other = (ProductCardPhysicalListWhSectionStorageTemperature) obj;
        return java.util.Objects.equals(this.min, other.min)
                && java.util.Objects.equals(this.max, other.max);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.min, this.max);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalListWhSectionStorageTemperature[")
                .append("min=").append(this.min)
                .append(", max=").append(this.max)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private BigDecimal min;
        private BigDecimal max;

        public Builder min(BigDecimal value) {
            this.min = value;
            return this;
        }

        public Builder max(BigDecimal value) {
            this.max = value;
            return this;
        }

        public ProductCardPhysicalListWhSectionStorageTemperature build() {
            return new ProductCardPhysicalListWhSectionStorageTemperature(min, max);
        }
    }
}
