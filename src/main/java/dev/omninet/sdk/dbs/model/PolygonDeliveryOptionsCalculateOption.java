package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonDeliveryOptionsCalculateOption {

    @JsonProperty("delivery_date_begin")
    private final OffsetDateTime deliveryDateBegin;
    @JsonProperty("delivery_date_end")
    private final OffsetDateTime deliveryDateEnd;
    @JsonProperty("price")
    private final BigDecimal price;
    @JsonProperty("currency")
    private final CommonCurrency currency;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonDeliveryOptionsCalculateOption(
            @JsonProperty("delivery_date_begin") OffsetDateTime deliveryDateBegin,
            @JsonProperty("delivery_date_end") OffsetDateTime deliveryDateEnd,
            @JsonProperty("price") BigDecimal price,
            @JsonProperty("currency") CommonCurrency currency) {
        this.deliveryDateBegin = deliveryDateBegin;
        this.deliveryDateEnd = deliveryDateEnd;
        this.price = price;
        this.currency = currency;
    }

    public OffsetDateTime deliveryDateBegin() {
        return this.deliveryDateBegin;
    }

    public OffsetDateTime deliveryDateEnd() {
        return this.deliveryDateEnd;
    }

    public BigDecimal price() {
        return this.price;
    }

    public CommonCurrency currency() {
        return this.currency;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonDeliveryOptionsCalculateOption)) {
            return false;
        }
        PolygonDeliveryOptionsCalculateOption other = (PolygonDeliveryOptionsCalculateOption) obj;
        return java.util.Objects.equals(this.deliveryDateBegin, other.deliveryDateBegin)
                && java.util.Objects.equals(this.deliveryDateEnd, other.deliveryDateEnd)
                && java.util.Objects.equals(this.price, other.price)
                && java.util.Objects.equals(this.currency, other.currency);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.deliveryDateBegin, this.deliveryDateEnd, this.price,
                this.currency);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonDeliveryOptionsCalculateOption[")
                .append("deliveryDateBegin=").append(this.deliveryDateBegin)
                .append(", deliveryDateEnd=").append(this.deliveryDateEnd)
                .append(", price=").append(this.price)
                .append(", currency=").append(this.currency)
                .append(']').toString();
    }

    public void validate() {
        if (deliveryDateBegin == null) {
            throw new IllegalArgumentException(
                    "PolygonDeliveryOptionsCalculateOption.deliveryDateBegin is required");
        }

        if (deliveryDateEnd == null) {
            throw new IllegalArgumentException(
                    "PolygonDeliveryOptionsCalculateOption.deliveryDateEnd is required");
        }

        if (price == null) {
            throw new IllegalArgumentException("PolygonDeliveryOptionsCalculateOption.price is required");
        }

        if (currency == null) {
            throw new IllegalArgumentException("PolygonDeliveryOptionsCalculateOption.currency is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OffsetDateTime deliveryDateBegin;
        private OffsetDateTime deliveryDateEnd;
        private BigDecimal price;
        private CommonCurrency currency;

        public Builder deliveryDateBegin(OffsetDateTime value) {
            this.deliveryDateBegin = value;
            return this;
        }

        public Builder deliveryDateEnd(OffsetDateTime value) {
            this.deliveryDateEnd = value;
            return this;
        }

        public Builder price(BigDecimal value) {
            this.price = value;
            return this;
        }

        public Builder currency(CommonCurrency value) {
            this.currency = value;
            return this;
        }

        public PolygonDeliveryOptionsCalculateOption build() {
            return new PolygonDeliveryOptionsCalculateOption(deliveryDateBegin, deliveryDateEnd, price,
                    currency);
        }
    }
}
