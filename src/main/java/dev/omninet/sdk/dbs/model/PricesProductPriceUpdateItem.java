package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PricesProductPriceUpdateItem {

    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("price")
    private final Long price;
    @JsonProperty("old_price")
    private final Long oldPrice;
    @JsonProperty("vat")
    private final CommonVat vat;
    @JsonProperty("min_price")
    private final Long minPrice;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PricesProductPriceUpdateItem(@JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("price") Long price,
            @JsonProperty("old_price") Long oldPrice,
            @JsonProperty("vat") CommonVat vat,
            @JsonProperty("min_price") Long minPrice) {
        this.productId = productId;
        this.offerId = offerId;
        this.price = price;
        this.oldPrice = oldPrice;
        this.vat = vat;
        this.minPrice = minPrice;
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

    public Long oldPrice() {
        return this.oldPrice;
    }

    public CommonVat vat() {
        return this.vat;
    }

    public Long minPrice() {
        return this.minPrice;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PricesProductPriceUpdateItem)) {
            return false;
        }
        PricesProductPriceUpdateItem other = (PricesProductPriceUpdateItem) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.price, other.price)
                && java.util.Objects.equals(this.oldPrice, other.oldPrice)
                && java.util.Objects.equals(this.vat, other.vat)
                && java.util.Objects.equals(this.minPrice, other.minPrice);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.price, this.oldPrice, this.vat,
                this.minPrice);
    }

    @Override
    public String toString() {
        return new StringBuilder("PricesProductPriceUpdateItem[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", price=").append(this.price)
                .append(", oldPrice=").append(this.oldPrice)
                .append(", vat=").append(this.vat)
                .append(", minPrice=").append(this.minPrice)
                .append(']').toString();
    }

    public void validate() {
        if (price == null) {
            throw new IllegalArgumentException("PricesProductPriceUpdateItem.price is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String productId;
        private String offerId;
        private Long price;
        private Long oldPrice;
        private CommonVat vat;
        private Long minPrice;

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

        public Builder oldPrice(Long value) {
            this.oldPrice = value;
            return this;
        }

        public Builder vat(CommonVat value) {
            this.vat = value;
            return this;
        }

        public Builder minPrice(Long value) {
            this.minPrice = value;
            return this;
        }

        public PricesProductPriceUpdateItem build() {
            return new PricesProductPriceUpdateItem(productId, offerId, price, oldPrice, vat, minPrice);
        }
    }
}
