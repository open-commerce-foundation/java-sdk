package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderTimeslotUpdateRequest {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("delivery_date_begin")
    private final OffsetDateTime deliveryDateBegin;
    @JsonProperty("delivery_date_end")
    private final OffsetDateTime deliveryDateEnd;
    @JsonProperty("changed_by")
    private final OrdersChangeInitiator changedBy;
    @JsonProperty("comment")
    private final String comment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderTimeslotUpdateRequest(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("delivery_date_begin") OffsetDateTime deliveryDateBegin,
            @JsonProperty("delivery_date_end") OffsetDateTime deliveryDateEnd,
            @JsonProperty("changed_by") OrdersChangeInitiator changedBy,
            @JsonProperty("comment") String comment) {
        this.merchantOrderId = merchantOrderId;
        this.deliveryDateBegin = deliveryDateBegin;
        this.deliveryDateEnd = deliveryDateEnd;
        this.changedBy = changedBy;
        this.comment = comment;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public OffsetDateTime deliveryDateBegin() {
        return this.deliveryDateBegin;
    }

    public OffsetDateTime deliveryDateEnd() {
        return this.deliveryDateEnd;
    }

    public OrdersChangeInitiator changedBy() {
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
        if (!(obj instanceof OrderTimeslotUpdateRequest)) {
            return false;
        }
        OrderTimeslotUpdateRequest other = (OrderTimeslotUpdateRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.deliveryDateBegin, other.deliveryDateBegin)
                && java.util.Objects.equals(this.deliveryDateEnd, other.deliveryDateEnd)
                && java.util.Objects.equals(this.changedBy, other.changedBy)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.deliveryDateBegin, this.deliveryDateEnd,
                this.changedBy, this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderTimeslotUpdateRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", deliveryDateBegin=").append(this.deliveryDateBegin)
                .append(", deliveryDateEnd=").append(this.deliveryDateEnd)
                .append(", changedBy=").append(this.changedBy)
                .append(", comment=").append(this.comment)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrderTimeslotUpdateRequest.merchantOrderId is required");
        }

        if (deliveryDateBegin == null) {
            throw new IllegalArgumentException("OrderTimeslotUpdateRequest.deliveryDateBegin is required");
        }

        if (deliveryDateEnd == null) {
            throw new IllegalArgumentException("OrderTimeslotUpdateRequest.deliveryDateEnd is required");
        }

        if (changedBy == null) {
            throw new IllegalArgumentException("OrderTimeslotUpdateRequest.changedBy is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private OffsetDateTime deliveryDateBegin;
        private OffsetDateTime deliveryDateEnd;
        private OrdersChangeInitiator changedBy;
        private String comment;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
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

        public Builder changedBy(OrdersChangeInitiator value) {
            this.changedBy = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public OrderTimeslotUpdateRequest build() {
            return new OrderTimeslotUpdateRequest(merchantOrderId, deliveryDateBegin, deliveryDateEnd,
                    changedBy, comment);
        }
    }
}
