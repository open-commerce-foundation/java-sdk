package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderUpdatesListResponse {

    @JsonProperty("order_updates")
    private final List<OrderUpdatesListItem> orderUpdates;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderUpdatesListResponse(@JsonProperty("order_updates") List<OrderUpdatesListItem> orderUpdates,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total) {
        this.orderUpdates = orderUpdates;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<OrderUpdatesListItem> orderUpdates() {
        return this.orderUpdates;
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
        if (!(obj instanceof OrderUpdatesListResponse)) {
            return false;
        }
        OrderUpdatesListResponse other = (OrderUpdatesListResponse) obj;
        return java.util.Objects.equals(this.orderUpdates, other.orderUpdates)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.orderUpdates, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderUpdatesListResponse[")
                .append("orderUpdates=").append(this.orderUpdates)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    public void validate() {
        if (orderUpdates == null) {
            throw new IllegalArgumentException("OrderUpdatesListResponse.orderUpdates is required");
        }
        if (orderUpdates != null) {
            for (var item2 : orderUpdates) {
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

        private List<OrderUpdatesListItem> orderUpdates;
        private String nextCursor;
        private Long total;

        public Builder orderUpdates(List<OrderUpdatesListItem> value) {
            this.orderUpdates = value;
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

        public OrderUpdatesListResponse build() {
            return new OrderUpdatesListResponse(orderUpdates, nextCursor, total);
        }
    }
}
