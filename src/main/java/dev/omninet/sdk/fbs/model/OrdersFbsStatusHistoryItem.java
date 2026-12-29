package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsStatusHistoryItem {

    @JsonProperty("status")
    private final OrdersFbsOrderStatus status;
    @JsonProperty("changed_by")
    private final OrdersFbsActorType changedBy;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;
    @JsonProperty("comment")
    private final String comment;
    @JsonProperty("reason_code")
    private final String reasonCode;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsStatusHistoryItem(@JsonProperty("status") OrdersFbsOrderStatus status,
            @JsonProperty("changed_by") OrdersFbsActorType changedBy,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt,
            @JsonProperty("comment") String comment,
            @JsonProperty("reason_code") String reasonCode) {
        this.status = status;
        this.changedBy = changedBy;
        this.changedAt = changedAt;
        this.updatedAt = updatedAt;
        this.comment = comment;
        this.reasonCode = reasonCode;
    }

    public OrdersFbsOrderStatus status() {
        return this.status;
    }

    public OrdersFbsActorType changedBy() {
        return this.changedBy;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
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
        if (!(obj instanceof OrdersFbsStatusHistoryItem)) {
            return false;
        }
        OrdersFbsStatusHistoryItem other = (OrdersFbsStatusHistoryItem) obj;
        return java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.changedBy, other.changedBy)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.comment, other.comment)
                && java.util.Objects.equals(this.reasonCode, other.reasonCode);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.status, this.changedBy, this.changedAt, this.updatedAt,
                this.comment, this.reasonCode);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsStatusHistoryItem[")
                .append("status=").append(this.status)
                .append(", changedBy=").append(this.changedBy)
                .append(", changedAt=").append(this.changedAt)
                .append(", updatedAt=").append(this.updatedAt)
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

        private OrdersFbsOrderStatus status;
        private OrdersFbsActorType changedBy;
        private OffsetDateTime changedAt;
        private OffsetDateTime updatedAt;
        private String comment;
        private String reasonCode;

        public Builder status(OrdersFbsOrderStatus value) {
            this.status = value;
            return this;
        }

        public Builder changedBy(OrdersFbsActorType value) {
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

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public Builder reasonCode(String value) {
            this.reasonCode = value;
            return this;
        }

        public OrdersFbsStatusHistoryItem build() {
            return new OrdersFbsStatusHistoryItem(status, changedBy, changedAt, updatedAt, comment,
                    reasonCode);
        }
    }
}
