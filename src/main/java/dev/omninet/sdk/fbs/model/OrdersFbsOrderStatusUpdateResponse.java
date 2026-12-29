package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderStatusUpdateResponse {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("status")
    private final OrdersFbsOrderStatus status;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderStatusUpdateResponse(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("status") OrdersFbsOrderStatus status,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt) {
        this.merchantOrderId = merchantOrderId;
        this.status = status;
        this.changedAt = changedAt;
        this.updatedAt = updatedAt;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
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
        if (!(obj instanceof OrdersFbsOrderStatusUpdateResponse)) {
            return false;
        }
        OrdersFbsOrderStatusUpdateResponse other = (OrdersFbsOrderStatusUpdateResponse) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.status, this.changedAt, this.updatedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderStatusUpdateResponse[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", status=").append(this.status)
                .append(", changedAt=").append(this.changedAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsOrderStatusUpdateResponse.merchantOrderId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private OrdersFbsOrderStatus status;
        private OffsetDateTime changedAt;
        private OffsetDateTime updatedAt;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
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

        public OrdersFbsOrderStatusUpdateResponse build() {
            return new OrdersFbsOrderStatusUpdateResponse(merchantOrderId, status, changedAt, updatedAt);
        }
    }
}
