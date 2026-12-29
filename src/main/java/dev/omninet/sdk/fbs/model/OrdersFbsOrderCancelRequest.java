package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderCancelRequest {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("reason_code")
    private final String reasonCode;
    @JsonProperty("reason_comment")
    private final String reasonComment;
    @JsonProperty("changed_at")
    private final String changedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderCancelRequest(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("reason_code") String reasonCode,
            @JsonProperty("reason_comment") String reasonComment,
            @JsonProperty("changed_at") String changedAt) {
        this.merchantOrderId = merchantOrderId;
        this.reasonCode = reasonCode;
        this.reasonComment = reasonComment;
        this.changedAt = changedAt;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String reasonCode() {
        return this.reasonCode;
    }

    public String reasonComment() {
        return this.reasonComment;
    }

    public String changedAt() {
        return this.changedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderCancelRequest)) {
            return false;
        }
        OrdersFbsOrderCancelRequest other = (OrdersFbsOrderCancelRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.reasonCode, other.reasonCode)
                && java.util.Objects.equals(this.reasonComment, other.reasonComment)
                && java.util.Objects.equals(this.changedAt, other.changedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.reasonCode, this.reasonComment,
                this.changedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderCancelRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", reasonCode=").append(this.reasonCode)
                .append(", reasonComment=").append(this.reasonComment)
                .append(", changedAt=").append(this.changedAt)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrdersFbsOrderCancelRequest.merchantOrderId is required");
        }

        if (reasonCode == null) {
            throw new IllegalArgumentException("OrdersFbsOrderCancelRequest.reasonCode is required");
        }

        if (changedAt == null) {
            throw new IllegalArgumentException("OrdersFbsOrderCancelRequest.changedAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String reasonCode;
        private String reasonComment;
        private String changedAt;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder reasonCode(String value) {
            this.reasonCode = value;
            return this;
        }

        public Builder reasonComment(String value) {
            this.reasonComment = value;
            return this;
        }

        public Builder changedAt(String value) {
            this.changedAt = value;
            return this;
        }

        public OrdersFbsOrderCancelRequest build() {
            return new OrdersFbsOrderCancelRequest(merchantOrderId, reasonCode, reasonComment, changedAt);
        }
    }
}
