package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class StocksProductStockListResponse {

    @JsonProperty("stocks")
    private final List<StocksProductStockListItem> stocks;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public StocksProductStockListResponse(@JsonProperty("stocks") List<StocksProductStockListItem> stocks,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total) {
        this.stocks = stocks;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<StocksProductStockListItem> stocks() {
        return this.stocks;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public Long total() {
        return this.total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StocksProductStockListResponse)) {
            return false;
        }
        StocksProductStockListResponse other = (StocksProductStockListResponse) obj;
        return java.util.Objects.equals(this.stocks, other.stocks)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.stocks, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("StocksProductStockListResponse[")
                .append("stocks=").append(this.stocks)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    public void validate() {
        if (stocks == null) {
            throw new IllegalArgumentException("StocksProductStockListResponse.stocks is required");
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

        private List<StocksProductStockListItem> stocks;
        private String nextCursor;
        private Long total;

        public Builder stocks(List<StocksProductStockListItem> value) {
            this.stocks = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public Builder total(Long value) {
            this.total = value;
            return this;
        }

        public StocksProductStockListResponse build() {
            return new StocksProductStockListResponse(stocks, nextCursor, total);
        }
    }
}
