package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderUpdatesListRequest {

    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Integer limit;
    @JsonProperty("filter")
    private final OrdersFbsOrderUpdatesListFilter filter;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderUpdatesListRequest(@JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Integer limit,
            @JsonProperty("filter") OrdersFbsOrderUpdatesListFilter filter) {
        this.cursor = cursor;
        this.limit = limit;
        this.filter = filter;
    }

    public String cursor() {
        return this.cursor;
    }

    public Integer limit() {
        return this.limit;
    }

    public OrdersFbsOrderUpdatesListFilter filter() {
        return this.filter;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderUpdatesListRequest)) {
            return false;
        }
        OrdersFbsOrderUpdatesListRequest other = (OrdersFbsOrderUpdatesListRequest) obj;
        return java.util.Objects.equals(this.cursor, other.cursor)
                && java.util.Objects.equals(this.limit, other.limit)
                && java.util.Objects.equals(this.filter, other.filter);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.cursor, this.limit, this.filter);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderUpdatesListRequest[")
                .append("cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(", filter=").append(this.filter)
                .append(']').toString();
    }

    public void validate() {
        if (limit == null) {
            throw new IllegalArgumentException("OrdersFbsOrderUpdatesListRequest.limit is required");
        }

        if (filter == null) {
            throw new IllegalArgumentException("OrdersFbsOrderUpdatesListRequest.filter is required");
        }
        if (filter != null) {
            filter.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String cursor;
        private Integer limit;
        private OrdersFbsOrderUpdatesListFilter filter;

        public Builder cursor(String value) {
            this.cursor = value;
            return this;
        }

        public Builder limit(Integer value) {
            this.limit = value;
            return this;
        }

        public Builder filter(OrdersFbsOrderUpdatesListFilter value) {
            this.filter = value;
            return this;
        }

        public OrdersFbsOrderUpdatesListRequest build() {
            return new OrdersFbsOrderUpdatesListRequest(cursor, limit, filter);
        }
    }
}
