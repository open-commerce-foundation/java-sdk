package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderDeliveryDateHistory {

    @JsonProperty("changed_by")
    private final OrdersChangeInitiator changedBy;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("delivery_date_begin")
    private final OffsetDateTime deliveryDateBegin;
    @JsonProperty("delivery_date_end")
    private final OffsetDateTime deliveryDateEnd;
    @JsonProperty("comment")
    private final String comment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderDeliveryDateHistory(@JsonProperty("changed_by") OrdersChangeInitiator changedBy,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("delivery_date_begin") OffsetDateTime deliveryDateBegin,
            @JsonProperty("delivery_date_end") OffsetDateTime deliveryDateEnd,
            @JsonProperty("comment") String comment) {
        this.changedBy = changedBy;
        this.changedAt = changedAt;
        this.deliveryDateBegin = deliveryDateBegin;
        this.deliveryDateEnd = deliveryDateEnd;
        this.comment = comment;
    }

    public OrdersChangeInitiator changedBy() {
        return this.changedBy;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public OffsetDateTime deliveryDateBegin() {
        return this.deliveryDateBegin;
    }

    public OffsetDateTime deliveryDateEnd() {
        return this.deliveryDateEnd;
    }

    public String comment() {
        return this.comment;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderDeliveryDateHistory)) {
            return false;
        }
        OrderDeliveryDateHistory other = (OrderDeliveryDateHistory) obj;
        return java.util.Objects.equals(this.changedBy, other.changedBy)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.deliveryDateBegin, other.deliveryDateBegin)
                && java.util.Objects.equals(this.deliveryDateEnd, other.deliveryDateEnd)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.changedBy, this.changedAt, this.deliveryDateBegin,
                this.deliveryDateEnd, this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderDeliveryDateHistory[")
                .append("changedBy=").append(this.changedBy)
                .append(", changedAt=").append(this.changedAt)
                .append(", deliveryDateBegin=").append(this.deliveryDateBegin)
                .append(", deliveryDateEnd=").append(this.deliveryDateEnd)
                .append(", comment=").append(this.comment)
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
        private OffsetDateTime deliveryDateBegin;
        private OffsetDateTime deliveryDateEnd;
        private String comment;

        public Builder changedBy(OrdersChangeInitiator value) {
            this.changedBy = value;
            return this;
        }

        public Builder changedAt(OffsetDateTime value) {
            this.changedAt = value;
            return this;
        }

        public Builder deliveryDateBegin(OffsetDateTime value) {
            this.deliveryDateBegin = value;
            return this;
        }

        public Builder deliveryDateEnd(OffsetDateTime value) {
            this.deliveryDateEnd = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public OrderDeliveryDateHistory build() {
            return new OrderDeliveryDateHistory(changedBy, changedAt, deliveryDateBegin, deliveryDateEnd,
                    comment);
        }
    }
}
