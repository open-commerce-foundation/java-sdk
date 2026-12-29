package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class StocksProductStockListRequest {

    @JsonProperty("filter")
    private final StocksProductStockListFilter filter;
    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Integer limit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public StocksProductStockListRequest(@JsonProperty("filter") StocksProductStockListFilter filter,
            @JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Integer limit) {
        this.filter = filter;
        this.cursor = cursor;
        this.limit = limit;
    }

    public StocksProductStockListFilter filter() {
        return this.filter;
    }

    public String cursor() {
        return this.cursor;
    }

    public Integer limit() {
        return this.limit;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StocksProductStockListRequest)) {
            return false;
        }
        StocksProductStockListRequest other = (StocksProductStockListRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.cursor, other.cursor)
                && java.util.Objects.equals(this.limit, other.limit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.cursor, this.limit);
    }

    @Override
    public String toString() {
        return new StringBuilder("StocksProductStockListRequest[")
                .append("filter=").append(this.filter)
                .append(", cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(']').toString();
    }

    public void validate() {
        if (filter == null) {
            throw new IllegalArgumentException("StocksProductStockListRequest.filter is required");
        }
        if (filter != null) {
            filter.validate();
        }

        if (limit == null) {
            throw new IllegalArgumentException("StocksProductStockListRequest.limit is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private StocksProductStockListFilter filter;
        private String cursor;
        private Integer limit;

        public Builder filter(StocksProductStockListFilter value) {
            this.filter = value;
            return this;
        }

        public Builder cursor(String value) {
            this.cursor = value;
            return this;
        }

        public Builder limit(Integer value) {
            this.limit = value;
            return this;
        }

        public StocksProductStockListRequest build() {
            return new StocksProductStockListRequest(filter, cursor, limit);
        }
    }
}
