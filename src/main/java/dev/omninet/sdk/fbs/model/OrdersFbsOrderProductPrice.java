package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderProductPrice {

    @JsonProperty("price_type")
    private final OrdersFbsOrderProductPriceType priceType;
    @JsonProperty("value")
    private final Long value;
    @JsonProperty("currency_code")
    private final CommonCurrency currencyCode;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderProductPrice(@JsonProperty("price_type") OrdersFbsOrderProductPriceType priceType,
            @JsonProperty("value") Long value,
            @JsonProperty("currency_code") CommonCurrency currencyCode) {
        this.priceType = priceType;
        this.value = value;
        this.currencyCode = currencyCode;
    }

    public OrdersFbsOrderProductPriceType priceType() {
        return this.priceType;
    }

    public Long value() {
        return this.value;
    }

    public CommonCurrency currencyCode() {
        return this.currencyCode;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderProductPrice)) {
            return false;
        }
        OrdersFbsOrderProductPrice other = (OrdersFbsOrderProductPrice) obj;
        return java.util.Objects.equals(this.priceType, other.priceType)
                && java.util.Objects.equals(this.value, other.value)
                && java.util.Objects.equals(this.currencyCode, other.currencyCode);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.priceType, this.value, this.currencyCode);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderProductPrice[")
                .append("priceType=").append(this.priceType)
                .append(", value=").append(this.value)
                .append(", currencyCode=").append(this.currencyCode)
                .append(']').toString();
    }

    public void validate() {
        if (priceType == null) {
            throw new IllegalArgumentException("OrdersFbsOrderProductPrice.priceType is required");
        }

        if (value == null) {
            throw new IllegalArgumentException("OrdersFbsOrderProductPrice.value is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OrdersFbsOrderProductPriceType priceType;
        private Long value;
        private CommonCurrency currencyCode;

        public Builder priceType(OrdersFbsOrderProductPriceType value) {
            this.priceType = value;
            return this;
        }

        public Builder value(Long value) {
            this.value = value;
            return this;
        }

        public Builder currencyCode(CommonCurrency value) {
            this.currencyCode = value;
            return this;
        }

        public OrdersFbsOrderProductPrice build() {
            return new OrdersFbsOrderProductPrice(priceType, value, currencyCode);
        }
    }
}
