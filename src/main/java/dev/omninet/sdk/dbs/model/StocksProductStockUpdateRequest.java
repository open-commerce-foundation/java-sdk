package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class StocksProductStockUpdateRequest {

    @JsonProperty("items")
    private final List<StocksProductStockUpdateItem> items;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public StocksProductStockUpdateRequest(@JsonProperty("items") List<StocksProductStockUpdateItem> items) {
        this.items = items;
    }

    public List<StocksProductStockUpdateItem> items() {
        return this.items;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StocksProductStockUpdateRequest)) {
            return false;
        }
        StocksProductStockUpdateRequest other = (StocksProductStockUpdateRequest) obj;
        return java.util.Objects.equals(this.items, other.items);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.items);
    }

    @Override
    public String toString() {
        return new StringBuilder("StocksProductStockUpdateRequest[")
                .append("items=").append(this.items)
                .append(']').toString();
    }

    public void validate() {
        if (items == null) {
            throw new IllegalArgumentException("StocksProductStockUpdateRequest.items is required");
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
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<StocksProductStockUpdateItem> items;

        public Builder items(List<StocksProductStockUpdateItem> value) {
            this.items = value;
            return this;
        }

        public StocksProductStockUpdateRequest build() {
            return new StocksProductStockUpdateRequest(items);
        }
    }
}
