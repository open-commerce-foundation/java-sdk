package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListWarrantyPeriod {

    @JsonProperty("time_period")
    private final Long timePeriod;
    @JsonProperty("time_unit")
    private final ProductCardPhysicalListTimeUnit timeUnit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListWarrantyPeriod(@JsonProperty("time_period") Long timePeriod,
            @JsonProperty("time_unit") ProductCardPhysicalListTimeUnit timeUnit) {
        this.timePeriod = timePeriod;
        this.timeUnit = timeUnit;
    }

    public Long timePeriod() {
        return this.timePeriod;
    }

    public ProductCardPhysicalListTimeUnit timeUnit() {
        return this.timeUnit;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalListWarrantyPeriod)) {
            return false;
        }
        ProductCardPhysicalListWarrantyPeriod other = (ProductCardPhysicalListWarrantyPeriod) obj;
        return java.util.Objects.equals(this.timePeriod, other.timePeriod)
                && java.util.Objects.equals(this.timeUnit, other.timeUnit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.timePeriod, this.timeUnit);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalListWarrantyPeriod[")
                .append("timePeriod=").append(this.timePeriod)
                .append(", timeUnit=").append(this.timeUnit)
                .append(']').toString();
    }

    public void validate() {
        if (timePeriod == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalListWarrantyPeriod.timePeriod is required");
        }

        if (timeUnit == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListWarrantyPeriod.timeUnit is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long timePeriod;
        private ProductCardPhysicalListTimeUnit timeUnit;

        public Builder timePeriod(Long value) {
            this.timePeriod = value;
            return this;
        }

        public Builder timeUnit(ProductCardPhysicalListTimeUnit value) {
            this.timeUnit = value;
            return this;
        }

        public ProductCardPhysicalListWarrantyPeriod build() {
            return new ProductCardPhysicalListWarrantyPeriod(timePeriod, timeUnit);
        }
    }
}
