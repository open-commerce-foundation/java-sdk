package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class StocksFboProductStockListResponse {

    @JsonProperty("stocks")
    private final List<StocksFboProductStockListItem> stocks;
    @JsonProperty("next_cursor")
    private final String nextCursor;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public StocksFboProductStockListResponse(
            @JsonProperty("stocks") List<StocksFboProductStockListItem> stocks,
            @JsonProperty("next_cursor") String nextCursor) {
        this.stocks = stocks;
        this.nextCursor = nextCursor;
    }

    public List<StocksFboProductStockListItem> stocks() {
        return this.stocks;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StocksFboProductStockListResponse)) {
            return false;
        }
        StocksFboProductStockListResponse other = (StocksFboProductStockListResponse) obj;
        return java.util.Objects.equals(this.stocks, other.stocks)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.stocks, this.nextCursor);
    }

    @Override
    public String toString() {
        return new StringBuilder("StocksFboProductStockListResponse[")
                .append("stocks=").append(this.stocks)
                .append(", nextCursor=").append(this.nextCursor)
                .append(']').toString();
    }

    public void validate() {
        if (stocks == null) {
            throw new IllegalArgumentException("StocksFboProductStockListResponse.stocks is required");
        }
        if (stocks != null) {
            for (var item2 : stocks) {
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

        private List<StocksFboProductStockListItem> stocks;
        private String nextCursor;

        public Builder stocks(List<StocksFboProductStockListItem> value) {
            this.stocks = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public StocksFboProductStockListResponse build() {
            return new StocksFboProductStockListResponse(stocks, nextCursor);
        }
    }
}
