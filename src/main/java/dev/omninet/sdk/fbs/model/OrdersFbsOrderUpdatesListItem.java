package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderUpdatesListItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("status")
    private final OrdersFbsOrderStatus status;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderUpdatesListItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("status") OrdersFbsOrderStatus status,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.status = status;
        this.changedAt = changedAt;
        this.updatedAt = updatedAt;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public OrdersFbsOrderStatus status() {
        return this.status;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderUpdatesListItem)) {
            return false;
        }
        OrdersFbsOrderUpdatesListItem other = (OrdersFbsOrderUpdatesListItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.status, this.changedAt,
                this.updatedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderUpdatesListItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", status=").append(this.status)
                .append(", changedAt=").append(this.changedAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrdersFbsOrderUpdatesListItem.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("OrdersFbsOrderUpdatesListItem.clientOrderId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFbsOrderUpdatesListItem.status is required");
        }

        if (changedAt == null) {
            throw new IllegalArgumentException("OrdersFbsOrderUpdatesListItem.changedAt is required");
        }

        if (updatedAt == null) {
            throw new IllegalArgumentException("OrdersFbsOrderUpdatesListItem.updatedAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String clientOrderId;
        private OrdersFbsOrderStatus status;
        private OffsetDateTime changedAt;
        private OffsetDateTime updatedAt;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder status(OrdersFbsOrderStatus value) {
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

        public OrdersFbsOrderUpdatesListItem build() {
            return new OrdersFbsOrderUpdatesListItem(merchantOrderId, clientOrderId, status, changedAt,
                    updatedAt);
        }
    }
}
