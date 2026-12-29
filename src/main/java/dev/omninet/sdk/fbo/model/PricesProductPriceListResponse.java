package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PricesProductPriceListResponse {

    @JsonProperty("prices")
    private final List<PricesProductPriceListItem> prices;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Integer total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PricesProductPriceListResponse(@JsonProperty("prices") List<PricesProductPriceListItem> prices,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Integer total) {
        this.prices = prices;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<PricesProductPriceListItem> prices() {
        return this.prices;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public Integer total() {
        return this.total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PricesProductPriceListResponse)) {
            return false;
        }
        PricesProductPriceListResponse other = (PricesProductPriceListResponse) obj;
        return java.util.Objects.equals(this.prices, other.prices)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.prices, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("PricesProductPriceListResponse[")
                .append("prices=").append(this.prices)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    public void validate() {
        if (prices == null) {
            throw new IllegalArgumentException("PricesProductPriceListResponse.prices is required");
        }
        if (prices != null) {
            for (var item2 : prices) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (nextCursor == null) {
            throw new IllegalArgumentException("PricesProductPriceListResponse.nextCursor is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<PricesProductPriceListItem> prices;
        private String nextCursor;
        private Integer total;

        public Builder prices(List<PricesProductPriceListItem> value) {
            this.prices = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public Builder total(Integer value) {
            this.total = value;
            return this;
        }

        public PricesProductPriceListResponse build() {
            return new PricesProductPriceListResponse(prices, nextCursor, total);
        }
    }
}
