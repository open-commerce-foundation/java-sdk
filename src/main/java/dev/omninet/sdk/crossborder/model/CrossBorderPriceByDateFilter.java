package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderPriceByDateFilter {

    @JsonProperty("product_id")
    private final List<String> productId;
    @JsonProperty("offer_id")
    private final List<String> offerId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderPriceByDateFilter(@JsonProperty("product_id") List<String> productId,
            @JsonProperty("offer_id") List<String> offerId) {
        this.productId = productId;
        this.offerId = offerId;
    }

    public List<String> productId() {
        return this.productId;
    }

    public List<String> offerId() {
        return this.offerId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderPriceByDateFilter)) {
            return false;
        }
        CrossBorderPriceByDateFilter other = (CrossBorderPriceByDateFilter) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderPriceByDateFilter[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> productId;
        private List<String> offerId;

        public Builder productId(List<String> value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(List<String> value) {
            this.offerId = value;
            return this;
        }

        public CrossBorderPriceByDateFilter build() {
            return new CrossBorderPriceByDateFilter(productId, offerId);
        }
    }
}
