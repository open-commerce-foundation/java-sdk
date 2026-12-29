package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderPriceCalculateResultItem {

    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("original_price")
    private final Long originalPrice;
    @JsonProperty("price")
    private final Long price;
    @JsonProperty("original_old_price")
    private final Long originalOldPrice;
    @JsonProperty("old_price")
    private final Long oldPrice;
    @JsonProperty("original_min_price")
    private final Long originalMinPrice;
    @JsonProperty("min_price")
    private final Long minPrice;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderPriceCalculateResultItem(@JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("original_price") Long originalPrice,
            @JsonProperty("price") Long price,
            @JsonProperty("original_old_price") Long originalOldPrice,
            @JsonProperty("old_price") Long oldPrice,
            @JsonProperty("original_min_price") Long originalMinPrice,
            @JsonProperty("min_price") Long minPrice) {
        this.productId = productId;
        this.offerId = offerId;
        this.originalPrice = originalPrice;
        this.price = price;
        this.originalOldPrice = originalOldPrice;
        this.oldPrice = oldPrice;
        this.originalMinPrice = originalMinPrice;
        this.minPrice = minPrice;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public Long originalPrice() {
        return this.originalPrice;
    }

    public Long price() {
        return this.price;
    }

    public Long originalOldPrice() {
        return this.originalOldPrice;
    }

    public Long oldPrice() {
        return this.oldPrice;
    }

    public Long originalMinPrice() {
        return this.originalMinPrice;
    }

    public Long minPrice() {
        return this.minPrice;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderPriceCalculateResultItem)) {
            return false;
        }
        CrossBorderPriceCalculateResultItem other = (CrossBorderPriceCalculateResultItem) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.originalPrice, other.originalPrice)
                && java.util.Objects.equals(this.price, other.price)
                && java.util.Objects.equals(this.originalOldPrice, other.originalOldPrice)
                && java.util.Objects.equals(this.oldPrice, other.oldPrice)
                && java.util.Objects.equals(this.originalMinPrice, other.originalMinPrice)
                && java.util.Objects.equals(this.minPrice, other.minPrice);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.originalPrice, this.price,
                this.originalOldPrice, this.oldPrice, this.originalMinPrice, this.minPrice);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderPriceCalculateResultItem[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", originalPrice=").append(this.originalPrice)
                .append(", price=").append(this.price)
                .append(", originalOldPrice=").append(this.originalOldPrice)
                .append(", oldPrice=").append(this.oldPrice)
                .append(", originalMinPrice=").append(this.originalMinPrice)
                .append(", minPrice=").append(this.minPrice)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String productId;
        private String offerId;
        private Long originalPrice;
        private Long price;
        private Long originalOldPrice;
        private Long oldPrice;
        private Long originalMinPrice;
        private Long minPrice;

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder originalPrice(Long value) {
            this.originalPrice = value;
            return this;
        }

        public Builder price(Long value) {
            this.price = value;
            return this;
        }

        public Builder originalOldPrice(Long value) {
            this.originalOldPrice = value;
            return this;
        }

        public Builder oldPrice(Long value) {
            this.oldPrice = value;
            return this;
        }

        public Builder originalMinPrice(Long value) {
            this.originalMinPrice = value;
            return this;
        }

        public Builder minPrice(Long value) {
            this.minPrice = value;
            return this;
        }

        public CrossBorderPriceCalculateResultItem build() {
            return new CrossBorderPriceCalculateResultItem(productId, offerId, originalPrice, price,
                    originalOldPrice, oldPrice, originalMinPrice, minPrice);
        }
    }
}
