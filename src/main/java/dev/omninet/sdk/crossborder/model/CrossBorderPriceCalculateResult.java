package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderPriceCalculateResult {

    @JsonProperty("original_currency")
    private final String originalCurrency;
    @JsonProperty("currency")
    private final String currency;
    @JsonProperty("rate")
    private final String rate;
    @JsonProperty("rate_date")
    private final String rateDate;
    @JsonProperty("items")
    private final List<CrossBorderPriceCalculateResultItem> items;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderPriceCalculateResult(@JsonProperty("original_currency") String originalCurrency,
            @JsonProperty("currency") String currency,
            @JsonProperty("rate") String rate,
            @JsonProperty("rate_date") String rateDate,
            @JsonProperty("items") List<CrossBorderPriceCalculateResultItem> items) {
        this.originalCurrency = originalCurrency;
        this.currency = currency;
        this.rate = rate;
        this.rateDate = rateDate;
        this.items = items;
    }

    public String originalCurrency() {
        return this.originalCurrency;
    }

    public String currency() {
        return this.currency;
    }

    public String rate() {
        return this.rate;
    }

    public String rateDate() {
        return this.rateDate;
    }

    public List<CrossBorderPriceCalculateResultItem> items() {
        return this.items;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderPriceCalculateResult)) {
            return false;
        }
        CrossBorderPriceCalculateResult other = (CrossBorderPriceCalculateResult) obj;
        return java.util.Objects.equals(this.originalCurrency, other.originalCurrency)
                && java.util.Objects.equals(this.currency, other.currency)
                && java.util.Objects.equals(this.rate, other.rate)
                && java.util.Objects.equals(this.rateDate, other.rateDate)
                && java.util.Objects.equals(this.items, other.items);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.originalCurrency, this.currency, this.rate, this.rateDate,
                this.items);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderPriceCalculateResult[")
                .append("originalCurrency=").append(this.originalCurrency)
                .append(", currency=").append(this.currency)
                .append(", rate=").append(this.rate)
                .append(", rateDate=").append(this.rateDate)
                .append(", items=").append(this.items)
                .append(']').toString();
    }

    public void validate() {
        if (originalCurrency != null && originalCurrency.codePointCount(0, originalCurrency.length()) < 3) {
            throw new IllegalArgumentException("originalCurrency minLength 3");
        }
        if (originalCurrency != null && originalCurrency.codePointCount(0, originalCurrency.length()) > 3) {
            throw new IllegalArgumentException("originalCurrency maxLength 3");
        }

        if (currency != null && currency.codePointCount(0, currency.length()) < 3) {
            throw new IllegalArgumentException("currency minLength 3");
        }
        if (currency != null && currency.codePointCount(0, currency.length()) > 3) {
            throw new IllegalArgumentException("currency maxLength 3");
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

        private String originalCurrency;
        private String currency;
        private String rate;
        private String rateDate;
        private List<CrossBorderPriceCalculateResultItem> items;

        public Builder originalCurrency(String value) {
            this.originalCurrency = value;
            return this;
        }

        public Builder currency(String value) {
            this.currency = value;
            return this;
        }

        public Builder rate(String value) {
            this.rate = value;
            return this;
        }

        public Builder rateDate(String value) {
            this.rateDate = value;
            return this;
        }

        public Builder items(List<CrossBorderPriceCalculateResultItem> value) {
            this.items = value;
            return this;
        }

        public CrossBorderPriceCalculateResult build() {
            return new CrossBorderPriceCalculateResult(originalCurrency, currency, rate, rateDate, items);
        }
    }
}
