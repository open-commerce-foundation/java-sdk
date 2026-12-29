package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderStatusUpdateRequest {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("status")
    private final OrdersFbsOrderStatusUpdateValue status;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("changed_by")
    private final OrdersFbsActorType changedBy;
    @JsonProperty("comment")
    private final String comment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderStatusUpdateRequest(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("status") OrdersFbsOrderStatusUpdateValue status,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("changed_by") OrdersFbsActorType changedBy,
            @JsonProperty("comment") String comment) {
        this.merchantOrderId = merchantOrderId;
        this.status = status;
        this.changedAt = changedAt;
        this.changedBy = changedBy;
        this.comment = comment;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public OrdersFbsOrderStatusUpdateValue status() {
        return this.status;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public OrdersFbsActorType changedBy() {
        return this.changedBy;
    }

    public String comment() {
        return this.comment;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderStatusUpdateRequest)) {
            return false;
        }
        OrdersFbsOrderStatusUpdateRequest other = (OrdersFbsOrderStatusUpdateRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.changedBy, other.changedBy)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.status, this.changedAt, this.changedBy,
                this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderStatusUpdateRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", status=").append(this.status)
                .append(", changedAt=").append(this.changedAt)
                .append(", changedBy=").append(this.changedBy)
                .append(", comment=").append(this.comment)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsOrderStatusUpdateRequest.merchantOrderId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFbsOrderStatusUpdateRequest.status is required");
        }

        if (changedAt == null) {
            throw new IllegalArgumentException("OrdersFbsOrderStatusUpdateRequest.changedAt is required");
        }

        if (changedBy == null) {
            throw new IllegalArgumentException("OrdersFbsOrderStatusUpdateRequest.changedBy is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private OrdersFbsOrderStatusUpdateValue status;
        private OffsetDateTime changedAt;
        private OrdersFbsActorType changedBy;
        private String comment;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder status(OrdersFbsOrderStatusUpdateValue value) {
            this.status = value;
            return this;
        }

        public Builder changedAt(OffsetDateTime value) {
            this.changedAt = value;
            return this;
        }

        public Builder changedBy(OrdersFbsActorType value) {
            this.changedBy = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public OrdersFbsOrderStatusUpdateRequest build() {
            return new OrdersFbsOrderStatusUpdateRequest(merchantOrderId, status, changedAt, changedBy,
                    comment);
        }
    }
}
