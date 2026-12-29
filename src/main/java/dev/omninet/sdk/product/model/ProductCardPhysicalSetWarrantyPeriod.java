package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalSetWarrantyPeriod {

    @JsonProperty("time_period")
    private final Long timePeriod;
    @JsonProperty("time_unit")
    private final ProductCardPhysicalSetTimeUnit timeUnit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalSetWarrantyPeriod(@JsonProperty("time_period") Long timePeriod,
            @JsonProperty("time_unit") ProductCardPhysicalSetTimeUnit timeUnit) {
        this.timePeriod = timePeriod;
        this.timeUnit = timeUnit;
    }

    public Long timePeriod() {
        return this.timePeriod;
    }

    public ProductCardPhysicalSetTimeUnit timeUnit() {
        return this.timeUnit;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalSetWarrantyPeriod)) {
            return false;
        }
        ProductCardPhysicalSetWarrantyPeriod other = (ProductCardPhysicalSetWarrantyPeriod) obj;
        return java.util.Objects.equals(this.timePeriod, other.timePeriod)
                && java.util.Objects.equals(this.timeUnit, other.timeUnit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.timePeriod, this.timeUnit);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalSetWarrantyPeriod[")
                .append("timePeriod=").append(this.timePeriod)
                .append(", timeUnit=").append(this.timeUnit)
                .append(']').toString();
    }

    public void validate() {
        if (timePeriod == null) {
            throw new IllegalArgumentException("ProductCardPhysicalSetWarrantyPeriod.timePeriod is required");
        }

        if (timeUnit == null) {
            throw new IllegalArgumentException("ProductCardPhysicalSetWarrantyPeriod.timeUnit is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long timePeriod;
        private ProductCardPhysicalSetTimeUnit timeUnit;

        public Builder timePeriod(Long value) {
            this.timePeriod = value;
            return this;
        }

        public Builder timeUnit(ProductCardPhysicalSetTimeUnit value) {
            this.timeUnit = value;
            return this;
        }

        public ProductCardPhysicalSetWarrantyPeriod build() {
            return new ProductCardPhysicalSetWarrantyPeriod(timePeriod, timeUnit);
        }
    }
}
