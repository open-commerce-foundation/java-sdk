package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderUpdatesListItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("status")
    private final OrderDbsStatus status;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;
    @JsonProperty("changed_by")
    private final OrdersChangeInitiator changedBy;
    @JsonProperty("actions")
    private final List<OrderStatusListAction> actions;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderUpdatesListItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("status") OrderDbsStatus status,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt,
            @JsonProperty("changed_by") OrdersChangeInitiator changedBy,
            @JsonProperty("actions") List<OrderStatusListAction> actions) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.status = status;
        this.changedAt = changedAt;
        this.updatedAt = updatedAt;
        this.changedBy = changedBy;
        this.actions = actions;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public OrderDbsStatus status() {
        return this.status;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    public OrdersChangeInitiator changedBy() {
        return this.changedBy;
    }

    public List<OrderStatusListAction> actions() {
        return this.actions;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderUpdatesListItem)) {
            return false;
        }
        OrderUpdatesListItem other = (OrderUpdatesListItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.changedBy, other.changedBy)
                && java.util.Objects.equals(this.actions, other.actions);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.status, this.changedAt,
                this.updatedAt, this.changedBy, this.actions);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderUpdatesListItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", status=").append(this.status)
                .append(", changedAt=").append(this.changedAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(", changedBy=").append(this.changedBy)
                .append(", actions=").append(this.actions)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrderUpdatesListItem.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("OrderUpdatesListItem.clientOrderId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrderUpdatesListItem.status is required");
        }

        if (changedAt == null) {
            throw new IllegalArgumentException("OrderUpdatesListItem.changedAt is required");
        }

        if (updatedAt == null) {
            throw new IllegalArgumentException("OrderUpdatesListItem.updatedAt is required");
        }

        if (changedBy == null) {
            throw new IllegalArgumentException("OrderUpdatesListItem.changedBy is required");
        }

        if (actions != null) {
            for (var item2 : actions) {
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

        private String merchantOrderId;
        private String clientOrderId;
        private OrderDbsStatus status;
        private OffsetDateTime changedAt;
        private OffsetDateTime updatedAt;
        private OrdersChangeInitiator changedBy;
        private List<OrderStatusListAction> actions;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder status(OrderDbsStatus value) {
            this.status = value;
            return this;
        }

        public Builder changedAt(OffsetDateTime value) {
            this.changedAt = value;
            return this;
        }

        public Builder updatedAt(OffsetDateTime value) {
            this.updatedAt = value;
            return this;
        }

        public Builder changedBy(OrdersChangeInitiator value) {
            this.changedBy = value;
            return this;
        }

        public Builder actions(List<OrderStatusListAction> value) {
            this.actions = value;
            return this;
        }

        public OrderUpdatesListItem build() {
            return new OrderUpdatesListItem(merchantOrderId, clientOrderId, status, changedAt, updatedAt,
                    changedBy, actions);
        }
    }
}
