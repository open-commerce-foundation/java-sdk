package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderCustomsItem {

    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("price")
    private final Long price;
    @JsonProperty("quantity")
    private final Integer quantity;
    @JsonProperty("weight")
    private final BigDecimal weight;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderCustomsItem(@JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("price") Long price,
            @JsonProperty("quantity") Integer quantity,
            @JsonProperty("weight") BigDecimal weight) {
        this.productId = productId;
        this.offerId = offerId;
        this.price = price;
        this.quantity = quantity;
        this.weight = weight;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public Long price() {
        return this.price;
    }

    public Integer quantity() {
        return this.quantity;
    }

    public BigDecimal weight() {
        return this.weight;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderCustomsItem)) {
            return false;
        }
        CrossBorderCustomsItem other = (CrossBorderCustomsItem) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.price, other.price)
                && java.util.Objects.equals(this.quantity, other.quantity)
                && java.util.Objects.equals(this.weight, other.weight);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.price, this.quantity, this.weight);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderCustomsItem[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", price=").append(this.price)
                .append(", quantity=").append(this.quantity)
                .append(", weight=").append(this.weight)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("1");
    private static final BigDecimal BOUND_2 = new BigDecimal("0");

    public void validate() {
        if (price == null) {
            throw new IllegalArgumentException("CrossBorderCustomsItem.price is required");
        }
        if (price != null && BigDecimal.valueOf(price.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("price minimum 1");
        }

        if (quantity == null) {
            throw new IllegalArgumentException("CrossBorderCustomsItem.quantity is required");
        }
        if (quantity != null && BigDecimal.valueOf(quantity.longValue()).compareTo(BOUND_1) < 0) {
            throw new IllegalArgumentException("quantity minimum 1");
        }

        if (weight == null) {
            throw new IllegalArgumentException("CrossBorderCustomsItem.weight is required");
        }
        if (weight != null && weight.compareTo(BOUND_2) <= 0) {
            throw new IllegalArgumentException("weight minimum 0");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String productId;
        private String offerId;
        private Long price;
        private Integer quantity;
        private BigDecimal weight;

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder price(Long value) {
            this.price = value;
            return this;
        }

        public Builder quantity(Integer value) {
            this.quantity = value;
            return this;
        }

        public Builder weight(BigDecimal value) {
            this.weight = value;
            return this;
        }

        public CrossBorderCustomsItem build() {
            return new CrossBorderCustomsItem(productId, offerId, price, quantity, weight);
        }
    }
}
