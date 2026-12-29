package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderPriceCalculateRequest {

    @JsonProperty("merchant_id")
    private final String merchantId;
    @JsonProperty("currency")
    private final String currency;
    @JsonProperty("target_currency")
    private final String targetCurrency;
    @JsonProperty("items")
    private final List<CrossBorderPriceCalculateItem> items;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderPriceCalculateRequest(@JsonProperty("merchant_id") String merchantId,
            @JsonProperty("currency") String currency,
            @JsonProperty("target_currency") String targetCurrency,
            @JsonProperty("items") List<CrossBorderPriceCalculateItem> items) {
        this.merchantId = merchantId;
        this.currency = currency;
        this.targetCurrency = targetCurrency;
        this.items = items;
    }

    public String merchantId() {
        return this.merchantId;
    }

    public String currency() {
        return this.currency;
    }

    public String targetCurrency() {
        return this.targetCurrency;
    }

    public List<CrossBorderPriceCalculateItem> items() {
        return this.items;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderPriceCalculateRequest)) {
            return false;
        }
        CrossBorderPriceCalculateRequest other = (CrossBorderPriceCalculateRequest) obj;
        return java.util.Objects.equals(this.merchantId, other.merchantId)
                && java.util.Objects.equals(this.currency, other.currency)
                && java.util.Objects.equals(this.targetCurrency, other.targetCurrency)
                && java.util.Objects.equals(this.items, other.items);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantId, this.currency, this.targetCurrency, this.items);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderPriceCalculateRequest[")
                .append("merchantId=").append(this.merchantId)
                .append(", currency=").append(this.currency)
                .append(", targetCurrency=").append(this.targetCurrency)
                .append(", items=").append(this.items)
                .append(']').toString();
    }

    public void validate() {
        if (merchantId == null) {
            throw new IllegalArgumentException("CrossBorderPriceCalculateRequest.merchantId is required");
        }

        if (currency == null) {
            throw new IllegalArgumentException("CrossBorderPriceCalculateRequest.currency is required");
        }
        if (currency != null && currency.codePointCount(0, currency.length()) < 3) {
            throw new IllegalArgumentException("currency minLength 3");
        }
        if (currency != null && currency.codePointCount(0, currency.length()) > 3) {
            throw new IllegalArgumentException("currency maxLength 3");
        }

        if (targetCurrency == null) {
            throw new IllegalArgumentException("CrossBorderPriceCalculateRequest.targetCurrency is required");
        }
        if (targetCurrency != null && targetCurrency.codePointCount(0, targetCurrency.length()) < 3) {
            throw new IllegalArgumentException("targetCurrency minLength 3");
        }
        if (targetCurrency != null && targetCurrency.codePointCount(0, targetCurrency.length()) > 3) {
            throw new IllegalArgumentException("targetCurrency maxLength 3");
        }

        if (items == null) {
            throw new IllegalArgumentException("CrossBorderPriceCalculateRequest.items is required");
        }
        if (items != null && items.size() < 1) {
            throw new IllegalArgumentException("items minItems 1");
        }
        if (items != null) {
            for (var item2 : items) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantId;
        private String currency;
        private String targetCurrency;
        private List<CrossBorderPriceCalculateItem> items;

        public Builder merchantId(String value) {
            this.merchantId = value;
            return this;
        }

        public Builder currency(String value) {
            this.currency = value;
            return this;
        }

        public Builder targetCurrency(String value) {
            this.targetCurrency = value;
            return this;
        }

        public Builder items(List<CrossBorderPriceCalculateItem> value) {
            this.items = value;
            return this;
        }

        public CrossBorderPriceCalculateRequest build() {
            return new CrossBorderPriceCalculateRequest(merchantId, currency, targetCurrency, items);
        }
    }
}
