package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardsCapabilitiesRequestLimit {

    @JsonProperty("count")
    private final Long count;
    @JsonProperty("period")
    private final ProductCardsCapabilitiesRequestLimitPeriod period;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardsCapabilitiesRequestLimit(@JsonProperty("count") Long count,
            @JsonProperty("period") ProductCardsCapabilitiesRequestLimitPeriod period) {
        this.count = count;
        this.period = period;
    }

    public Long count() {
        return this.count;
    }

    public ProductCardsCapabilitiesRequestLimitPeriod period() {
        return this.period;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardsCapabilitiesRequestLimit)) {
            return false;
        }
        ProductCardsCapabilitiesRequestLimit other = (ProductCardsCapabilitiesRequestLimit) obj;
        return java.util.Objects.equals(this.count, other.count)
                && java.util.Objects.equals(this.period, other.period);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.count, this.period);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardsCapabilitiesRequestLimit[")
                .append("count=").append(this.count)
                .append(", period=").append(this.period)
                .append(']').toString();
    }

    public void validate() {
        if (count == null) {
            throw new IllegalArgumentException("ProductCardsCapabilitiesRequestLimit.count is required");
        }

        if (period == null) {
            throw new IllegalArgumentException("ProductCardsCapabilitiesRequestLimit.period is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long count;
        private ProductCardsCapabilitiesRequestLimitPeriod period;

        public Builder count(Long value) {
            this.count = value;
            return this;
        }

        public Builder period(ProductCardsCapabilitiesRequestLimitPeriod value) {
            this.period = value;
            return this;
        }

        public ProductCardsCapabilitiesRequestLimit build() {
            return new ProductCardsCapabilitiesRequestLimit(count, period);
        }
    }
}
