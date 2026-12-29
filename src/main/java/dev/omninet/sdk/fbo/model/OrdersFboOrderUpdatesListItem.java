package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFboOrderUpdatesListItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("status")
    private final OrdersFboOrderStatus status;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("changed_by")
    private final OrdersFboChangeInitiator changedBy;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFboOrderUpdatesListItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("status") OrdersFboOrderStatus status,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("changed_by") OrdersFboChangeInitiator changedBy) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.status = status;
        this.changedAt = changedAt;
        this.changedBy = changedBy;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public OrdersFboOrderStatus status() {
        return this.status;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public OrdersFboChangeInitiator changedBy() {
        return this.changedBy;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFboOrderUpdatesListItem)) {
            return false;
        }
        OrdersFboOrderUpdatesListItem other = (OrdersFboOrderUpdatesListItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.changedBy, other.changedBy);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.status, this.changedAt,
                this.changedBy);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFboOrderUpdatesListItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", status=").append(this.status)
                .append(", changedAt=").append(this.changedAt)
                .append(", changedBy=").append(this.changedBy)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrdersFboOrderUpdatesListItem.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("OrdersFboOrderUpdatesListItem.clientOrderId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFboOrderUpdatesListItem.status is required");
        }

        if (changedAt == null) {
            throw new IllegalArgumentException("OrdersFboOrderUpdatesListItem.changedAt is required");
        }

        if (changedBy == null) {
            throw new IllegalArgumentException("OrdersFboOrderUpdatesListItem.changedBy is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String clientOrderId;
        private OrdersFboOrderStatus status;
        private OffsetDateTime changedAt;
        private OrdersFboChangeInitiator changedBy;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder status(OrdersFboOrderStatus value) {
            this.status = value;
            return this;
        }

        public Builder changedAt(OffsetDateTime value) {
            this.changedAt = value;
            return this;
        }

        public Builder changedBy(OrdersFboChangeInitiator value) {
            this.changedBy = value;
            return this;
        }

        public OrdersFboOrderUpdatesListItem build() {
            return new OrdersFboOrderUpdatesListItem(merchantOrderId, clientOrderId, status, changedAt,
                    changedBy);
        }
    }
}
