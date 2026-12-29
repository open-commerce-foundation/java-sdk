package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFboOrderProductPrice {

    @JsonProperty("price_type")
    private final OrdersFboOrderProductPriceType priceType;
    @JsonProperty("value")
    private final Long value;
    @JsonProperty("currency_code")
    private final CommonCurrency currencyCode;
    @JsonProperty("vat")
    private final CommonVat vat;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFboOrderProductPrice(@JsonProperty("price_type") OrdersFboOrderProductPriceType priceType,
            @JsonProperty("value") Long value,
            @JsonProperty("currency_code") CommonCurrency currencyCode,
            @JsonProperty("vat") CommonVat vat) {
        this.priceType = priceType;
        this.value = value;
        this.currencyCode = currencyCode;
        this.vat = vat;
    }

    public OrdersFboOrderProductPriceType priceType() {
        return this.priceType;
    }

    public Long value() {
        return this.value;
    }

    public CommonCurrency currencyCode() {
        return this.currencyCode;
    }

    public CommonVat vat() {
        return this.vat;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFboOrderProductPrice)) {
            return false;
        }
        OrdersFboOrderProductPrice other = (OrdersFboOrderProductPrice) obj;
        return java.util.Objects.equals(this.priceType, other.priceType)
                && java.util.Objects.equals(this.value, other.value)
                && java.util.Objects.equals(this.currencyCode, other.currencyCode)
                && java.util.Objects.equals(this.vat, other.vat);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.priceType, this.value, this.currencyCode, this.vat);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFboOrderProductPrice[")
                .append("priceType=").append(this.priceType)
                .append(", value=").append(this.value)
                .append(", currencyCode=").append(this.currencyCode)
                .append(", vat=").append(this.vat)
                .append(']').toString();
    }

    public void validate() {
        if (priceType == null) {
            throw new IllegalArgumentException("OrdersFboOrderProductPrice.priceType is required");
        }

        if (value == null) {
            throw new IllegalArgumentException("OrdersFboOrderProductPrice.value is required");
        }

        if (currencyCode == null) {
            throw new IllegalArgumentException("OrdersFboOrderProductPrice.currencyCode is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OrdersFboOrderProductPriceType priceType;
        private Long value;
        private CommonCurrency currencyCode;
        private CommonVat vat;

        public Builder priceType(OrdersFboOrderProductPriceType value) {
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

        public Builder vat(CommonVat value) {
            this.vat = value;
            return this;
        }

        public OrdersFboOrderProductPrice build() {
            return new OrdersFboOrderProductPrice(priceType, value, currencyCode, vat);
        }
    }
}
