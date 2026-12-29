package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PricesProductPriceUpdateRequest {

    @JsonProperty("items")
    private final List<PricesProductPriceUpdateItem> items;
    @JsonProperty("currency")
    private final CommonCurrency currency;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PricesProductPriceUpdateRequest(@JsonProperty("items") List<PricesProductPriceUpdateItem> items,
            @JsonProperty("currency") CommonCurrency currency) {
        this.items = items;
        this.currency = currency;
    }

    public List<PricesProductPriceUpdateItem> items() {
        return this.items;
    }

    public CommonCurrency currency() {
        return this.currency;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PricesProductPriceUpdateRequest)) {
            return false;
        }
        PricesProductPriceUpdateRequest other = (PricesProductPriceUpdateRequest) obj;
        return java.util.Objects.equals(this.items, other.items)
                && java.util.Objects.equals(this.currency, other.currency);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.items, this.currency);
    }

    @Override
    public String toString() {
        return new StringBuilder("PricesProductPriceUpdateRequest[")
                .append("items=").append(this.items)
                .append(", currency=").append(this.currency)
                .append(']').toString();
    }

    public void validate() {
        if (items == null) {
            throw new IllegalArgumentException("PricesProductPriceUpdateRequest.items is required");
        }
        if (items != null && items.size() > 200) {
            throw new IllegalArgumentException("items maxItems 200");
        }
        if (items != null) {
            for (var item2 : items) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (currency == null) {
            throw new IllegalArgumentException("PricesProductPriceUpdateRequest.currency is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<PricesProductPriceUpdateItem> items;
        private CommonCurrency currency;

        public Builder items(List<PricesProductPriceUpdateItem> value) {
            this.items = value;
            return this;
        }

        public Builder currency(CommonCurrency value) {
            this.currency = value;
            return this;
        }

        public PricesProductPriceUpdateRequest build() {
            return new PricesProductPriceUpdateRequest(items, currency);
        }
    }
}
