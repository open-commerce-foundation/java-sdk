package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderCustomsCalculateRequest {

    @JsonProperty("currency")
    private final String currency;
    @JsonProperty("items")
    private final List<CrossBorderCustomsItem> items;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderCustomsCalculateRequest(@JsonProperty("currency") String currency,
            @JsonProperty("items") List<CrossBorderCustomsItem> items) {
        this.currency = currency;
        this.items = items;
    }

    public String currency() {
        return this.currency;
    }

    public List<CrossBorderCustomsItem> items() {
        return this.items;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderCustomsCalculateRequest)) {
            return false;
        }
        CrossBorderCustomsCalculateRequest other = (CrossBorderCustomsCalculateRequest) obj;
        return java.util.Objects.equals(this.currency, other.currency)
                && java.util.Objects.equals(this.items, other.items);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.currency, this.items);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderCustomsCalculateRequest[")
                .append("currency=").append(this.currency)
                .append(", items=").append(this.items)
                .append(']').toString();
    }

    public void validate() {
        if (currency == null) {
            throw new IllegalArgumentException("CrossBorderCustomsCalculateRequest.currency is required");
        }
        if (currency != null && currency.codePointCount(0, currency.length()) < 3) {
            throw new IllegalArgumentException("currency minLength 3");
        }
        if (currency != null && currency.codePointCount(0, currency.length()) > 3) {
            throw new IllegalArgumentException("currency maxLength 3");
        }

        if (items == null) {
            throw new IllegalArgumentException("CrossBorderCustomsCalculateRequest.items is required");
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

        private String currency;
        private List<CrossBorderCustomsItem> items;

        public Builder currency(String value) {
            this.currency = value;
            return this;
        }

        public Builder items(List<CrossBorderCustomsItem> value) {
            this.items = value;
            return this;
        }

        public CrossBorderCustomsCalculateRequest build() {
            return new CrossBorderCustomsCalculateRequest(currency, items);
        }
    }
}
