package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderStatusUpdateResponse {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("status")
    private final OrderDbsStatus status;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;
    @JsonProperty("reason_code")
    private final String reasonCode;
    @JsonProperty("comment")
    private final String comment;
    @JsonProperty("errors")
    private final List<OrderStatusUpdateFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderStatusUpdateResponse(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("status") OrderDbsStatus status,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt,
            @JsonProperty("reason_code") String reasonCode,
            @JsonProperty("comment") String comment,
            @JsonProperty("errors") List<OrderStatusUpdateFieldError> errors) {
        this.merchantOrderId = merchantOrderId;
        this.status = status;
        this.changedAt = changedAt;
        this.updatedAt = updatedAt;
        this.reasonCode = reasonCode;
        this.comment = comment;
        this.errors = errors;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public OrderDbsStatus status() {
        return this.status;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    public String reasonCode() {
        return this.reasonCode;
    }

    public String comment() {
        return this.comment;
    }

    public List<OrderStatusUpdateFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusUpdateResponse)) {
            return false;
        }
        OrderStatusUpdateResponse other = (OrderStatusUpdateResponse) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.reasonCode, other.reasonCode)
                && java.util.Objects.equals(this.comment, other.comment)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.status, this.changedAt, this.updatedAt,
                this.reasonCode, this.comment, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderStatusUpdateResponse[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", status=").append(this.status)
                .append(", changedAt=").append(this.changedAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(", reasonCode=").append(this.reasonCode)
                .append(", comment=").append(this.comment)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrderStatusUpdateResponse.merchantOrderId is required");
        }

        if (errors != null) {
            for (var item2 : errors) {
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
        private OffsetDateTime changedAt;
        private OffsetDateTime updatedAt;
        private String reasonCode;
        private String comment;
        private List<OrderStatusUpdateFieldError> errors;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder status(OrderDbsStatus value) {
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

        public Builder reasonCode(String value) {
            this.reasonCode = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public Builder errors(List<OrderStatusUpdateFieldError> value) {
            this.errors = value;
            return this;
        }

        public OrderStatusUpdateResponse build() {
            return new OrderStatusUpdateResponse(merchantOrderId, status, changedAt, updatedAt, reasonCode,
                    comment, errors);
        }
    }
}
