package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderStatusHistory {

    @JsonProperty("changed_by")
    private final OrdersChangeInitiator changedBy;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;
    @JsonProperty("status")
    private final OrderDbsStatus status;
    @JsonProperty("comment")
    private final String comment;
    @JsonProperty("reason_code")
    private final String reasonCode;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderStatusHistory(@JsonProperty("changed_by") OrdersChangeInitiator changedBy,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt,
            @JsonProperty("status") OrderDbsStatus status,
            @JsonProperty("comment") String comment,
            @JsonProperty("reason_code") String reasonCode) {
        this.changedBy = changedBy;
        this.changedAt = changedAt;
        this.updatedAt = updatedAt;
        this.status = status;
        this.comment = comment;
        this.reasonCode = reasonCode;
    }

    public OrdersChangeInitiator changedBy() {
        return this.changedBy;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    public OrderDbsStatus status() {
        return this.status;
    }

    public String comment() {
        return this.comment;
    }

    public String reasonCode() {
        return this.reasonCode;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusHistory)) {
            return false;
        }
        OrderStatusHistory other = (OrderStatusHistory) obj;
        return java.util.Objects.equals(this.changedBy, other.changedBy)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.comment, other.comment)
                && java.util.Objects.equals(this.reasonCode, other.reasonCode);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.changedBy, this.changedAt, this.updatedAt, this.status,
                this.comment, this.reasonCode);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderStatusHistory[")
                .append("changedBy=").append(this.changedBy)
                .append(", changedAt=").append(this.changedAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(", status=").append(this.status)
                .append(", comment=").append(this.comment)
                .append(", reasonCode=").append(this.reasonCode)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OrdersChangeInitiator changedBy;
        private OffsetDateTime changedAt;
        private OffsetDateTime updatedAt;
        private OrderDbsStatus status;
        private String comment;
        private String reasonCode;

        public Builder changedBy(OrdersChangeInitiator value) {
            this.changedBy = value;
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

        public Builder status(OrderDbsStatus value) {
            this.status = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public Builder reasonCode(String value) {
            this.reasonCode = value;
            return this;
        }

        public OrderStatusHistory build() {
            return new OrderStatusHistory(changedBy, changedAt, updatedAt, status, comment, reasonCode);
        }
    }
}
