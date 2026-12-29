package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderStatusUpdateRequest {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("status")
    private final OrderDbsStatus status;
    @JsonProperty("comment")
    private final String comment;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("changed_by")
    private final OrdersChangeInitiator changedBy;
    @JsonProperty("actions")
    private final List<OrderAction> actions;
    @JsonProperty("reason_code")
    private final String reasonCode;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderStatusUpdateRequest(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("status") OrderDbsStatus status,
            @JsonProperty("comment") String comment,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("changed_by") OrdersChangeInitiator changedBy,
            @JsonProperty("actions") List<OrderAction> actions,
            @JsonProperty("reason_code") String reasonCode) {
        this.merchantOrderId = merchantOrderId;
        this.status = status;
        this.comment = comment;
        this.changedAt = changedAt;
        this.changedBy = changedBy;
        this.actions = actions;
        this.reasonCode = reasonCode;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public OrderDbsStatus status() {
        return this.status;
    }

    public String comment() {
        return this.comment;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public OrdersChangeInitiator changedBy() {
        return this.changedBy;
    }

    public List<OrderAction> actions() {
        return this.actions;
    }

    public String reasonCode() {
        return this.reasonCode;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusUpdateRequest)) {
            return false;
        }
        OrderStatusUpdateRequest other = (OrderStatusUpdateRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.comment, other.comment)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.changedBy, other.changedBy)
                && java.util.Objects.equals(this.actions, other.actions)
                && java.util.Objects.equals(this.reasonCode, other.reasonCode);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.status, this.comment, this.changedAt,
                this.changedBy, this.actions, this.reasonCode);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderStatusUpdateRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", status=").append(this.status)
                .append(", comment=").append(this.comment)
                .append(", changedAt=").append(this.changedAt)
                .append(", changedBy=").append(this.changedBy)
                .append(", actions=").append(this.actions)
                .append(", reasonCode=").append(this.reasonCode)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrderStatusUpdateRequest.merchantOrderId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrderStatusUpdateRequest.status is required");
        }

        if (changedAt == null) {
            throw new IllegalArgumentException("OrderStatusUpdateRequest.changedAt is required");
        }

        if (changedBy == null) {
            throw new IllegalArgumentException("OrderStatusUpdateRequest.changedBy is required");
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
        private OrderDbsStatus status;
        private String comment;
        private OffsetDateTime changedAt;
        private OrdersChangeInitiator changedBy;
        private List<OrderAction> actions;
        private String reasonCode;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder status(OrderDbsStatus value) {
            this.status = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public Builder changedAt(OffsetDateTime value) {
            this.changedAt = value;
            return this;
        }

        public Builder changedBy(OrdersChangeInitiator value) {
            this.changedBy = value;
            return this;
        }

        public Builder actions(List<OrderAction> value) {
            this.actions = value;
            return this;
        }

        public Builder reasonCode(String value) {
            this.reasonCode = value;
            return this;
        }

        public OrderStatusUpdateRequest build() {
            return new OrderStatusUpdateRequest(merchantOrderId, status, comment, changedAt, changedBy,
                    actions, reasonCode);
        }
    }
}
