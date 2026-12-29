package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFboOrderListResponse {

    @JsonProperty("orders")
    private final List<OrdersFboOrderListItem> orders;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFboOrderListResponse(@JsonProperty("orders") List<OrdersFboOrderListItem> orders,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total) {
        this.orders = orders;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<OrdersFboOrderListItem> orders() {
        return this.orders;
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
        if (!(obj instanceof OrdersFboOrderListResponse)) {
            return false;
        }
        OrdersFboOrderListResponse other = (OrdersFboOrderListResponse) obj;
        return java.util.Objects.equals(this.orders, other.orders)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.orders, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFboOrderListResponse[")
                .append("orders=").append(this.orders)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    public void validate() {
        if (orders == null) {
            throw new IllegalArgumentException("OrdersFboOrderListResponse.orders is required");
        }
        if (orders != null) {
            for (var item2 : orders) {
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

        private List<OrdersFboOrderListItem> orders;
        private String nextCursor;
        private Long total;

        public Builder orders(List<OrdersFboOrderListItem> value) {
            this.orders = value;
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

        public OrdersFboOrderListResponse build() {
            return new OrdersFboOrderListResponse(orders, nextCursor, total);
        }
    }
}
