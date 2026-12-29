package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderOrderCancelRequest {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("reason_comment")
    private final String reasonComment;
    @JsonProperty("reason_code")
    private final String reasonCode;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderOrderCancelRequest(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("reason_comment") String reasonComment,
            @JsonProperty("reason_code") String reasonCode) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.reasonComment = reasonComment;
        this.reasonCode = reasonCode;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public String reasonComment() {
        return this.reasonComment;
    }

    public String reasonCode() {
        return this.reasonCode;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderOrderCancelRequest)) {
            return false;
        }
        CrossBorderOrderCancelRequest other = (CrossBorderOrderCancelRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.reasonComment, other.reasonComment)
                && java.util.Objects.equals(this.reasonCode, other.reasonCode);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.reasonComment,
                this.reasonCode);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderOrderCancelRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", reasonComment=").append(this.reasonComment)
                .append(", reasonCode=").append(this.reasonCode)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("CrossBorderOrderCancelRequest.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("CrossBorderOrderCancelRequest.clientOrderId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String clientOrderId;
        private String reasonComment;
        private String reasonCode;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder reasonComment(String value) {
            this.reasonComment = value;
            return this;
        }

        public Builder reasonCode(String value) {
            this.reasonCode = value;
            return this;
        }

        public CrossBorderOrderCancelRequest build() {
            return new CrossBorderOrderCancelRequest(merchantOrderId, clientOrderId, reasonComment,
                    reasonCode);
        }
    }
}
