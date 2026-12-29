package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFboOrderStatusHistoryItem {

    @JsonProperty("status")
    private final OrdersFboOrderStatus status;
    @JsonProperty("changed_by")
    private final OrdersFboChangeInitiator changedBy;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("comment")
    private final String comment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFboOrderStatusHistoryItem(@JsonProperty("status") OrdersFboOrderStatus status,
            @JsonProperty("changed_by") OrdersFboChangeInitiator changedBy,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("comment") String comment) {
        this.status = status;
        this.changedBy = changedBy;
        this.changedAt = changedAt;
        this.comment = comment;
    }

    public OrdersFboOrderStatus status() {
        return this.status;
    }

    public OrdersFboChangeInitiator changedBy() {
        return this.changedBy;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public String comment() {
        return this.comment;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFboOrderStatusHistoryItem)) {
            return false;
        }
        OrdersFboOrderStatusHistoryItem other = (OrdersFboOrderStatusHistoryItem) obj;
        return java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.changedBy, other.changedBy)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.status, this.changedBy, this.changedAt, this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFboOrderStatusHistoryItem[")
                .append("status=").append(this.status)
                .append(", changedBy=").append(this.changedBy)
                .append(", changedAt=").append(this.changedAt)
                .append(", comment=").append(this.comment)
                .append(']').toString();
    }

    public void validate() {
        if (status == null) {
            throw new IllegalArgumentException("OrdersFboOrderStatusHistoryItem.status is required");
        }

        if (changedBy == null) {
            throw new IllegalArgumentException("OrdersFboOrderStatusHistoryItem.changedBy is required");
        }

        if (changedAt == null) {
            throw new IllegalArgumentException("OrdersFboOrderStatusHistoryItem.changedAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OrdersFboOrderStatus status;
        private OrdersFboChangeInitiator changedBy;
        private OffsetDateTime changedAt;
        private String comment;

        public Builder status(OrdersFboOrderStatus value) {
            this.status = value;
            return this;
        }

        public Builder changedBy(OrdersFboChangeInitiator value) {
            this.changedBy = value;
            return this;
        }

        public Builder changedAt(OffsetDateTime value) {
            this.changedAt = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public OrdersFboOrderStatusHistoryItem build() {
            return new OrdersFboOrderStatusHistoryItem(status, changedBy, changedAt, comment);
        }
    }
}
