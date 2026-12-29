package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderPriceByDateItem {

    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("price")
    private final Long price;
    @JsonProperty("currency")
    private final String currency;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderPriceByDateItem(@JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("price") Long price,
            @JsonProperty("currency") String currency) {
        this.productId = productId;
        this.offerId = offerId;
        this.price = price;
        this.currency = currency;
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

    public String currency() {
        return this.currency;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderPriceByDateItem)) {
            return false;
        }
        CrossBorderPriceByDateItem other = (CrossBorderPriceByDateItem) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.price, other.price)
                && java.util.Objects.equals(this.currency, other.currency);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.price, this.currency);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderPriceByDateItem[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", price=").append(this.price)
                .append(", currency=").append(this.currency)
                .append(']').toString();
    }

    public void validate() {
        if (price == null) {
            throw new IllegalArgumentException("CrossBorderPriceByDateItem.price is required");
        }

        if (currency == null) {
            throw new IllegalArgumentException("CrossBorderPriceByDateItem.currency is required");
        }
        if (currency != null && currency.codePointCount(0, currency.length()) < 3) {
            throw new IllegalArgumentException("currency minLength 3");
        }
        if (currency != null && currency.codePointCount(0, currency.length()) > 3) {
            throw new IllegalArgumentException("currency maxLength 3");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String productId;
        private String offerId;
        private Long price;
        private String currency;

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

        public Builder currency(String value) {
            this.currency = value;
            return this;
        }

        public CrossBorderPriceByDateItem build() {
            return new CrossBorderPriceByDateItem(productId, offerId, price, currency);
        }
    }
}
