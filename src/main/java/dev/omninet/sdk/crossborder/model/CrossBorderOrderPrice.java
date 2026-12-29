package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderOrderPrice {

    @JsonProperty("price_type")
    private final CrossBorderOrderPriceType priceType;
    @JsonProperty("value")
    private final Long value;
    @JsonProperty("currency_code")
    private final String currencyCode;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderOrderPrice(@JsonProperty("price_type") CrossBorderOrderPriceType priceType,
            @JsonProperty("value") Long value,
            @JsonProperty("currency_code") String currencyCode) {
        this.priceType = priceType;
        this.value = value;
        this.currencyCode = currencyCode;
    }

    public CrossBorderOrderPriceType priceType() {
        return this.priceType;
    }

    public Long value() {
        return this.value;
    }

    public String currencyCode() {
        return this.currencyCode;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderOrderPrice)) {
            return false;
        }
        CrossBorderOrderPrice other = (CrossBorderOrderPrice) obj;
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
        return new StringBuilder("CrossBorderOrderPrice[")
                .append("priceType=").append(this.priceType)
                .append(", value=").append(this.value)
                .append(", currencyCode=").append(this.currencyCode)
                .append(']').toString();
    }

    public void validate() {
        if (priceType == null) {
            throw new IllegalArgumentException("CrossBorderOrderPrice.priceType is required");
        }

        if (value == null) {
            throw new IllegalArgumentException("CrossBorderOrderPrice.value is required");
        }

        if (currencyCode == null) {
            throw new IllegalArgumentException("CrossBorderOrderPrice.currencyCode is required");
        }
        if (currencyCode != null && currencyCode.codePointCount(0, currencyCode.length()) < 3) {
            throw new IllegalArgumentException("currencyCode minLength 3");
        }
        if (currencyCode != null && currencyCode.codePointCount(0, currencyCode.length()) > 3) {
            throw new IllegalArgumentException("currencyCode maxLength 3");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private CrossBorderOrderPriceType priceType;
        private Long value;
        private String currencyCode;

        public Builder priceType(CrossBorderOrderPriceType value) {
            this.priceType = value;
            return this;
        }

        public Builder value(Long value) {
            this.value = value;
            return this;
        }

        public Builder currencyCode(String value) {
            this.currencyCode = value;
            return this;
        }

        public CrossBorderOrderPrice build() {
            return new CrossBorderOrderPrice(priceType, value, currencyCode);
        }
    }
}
