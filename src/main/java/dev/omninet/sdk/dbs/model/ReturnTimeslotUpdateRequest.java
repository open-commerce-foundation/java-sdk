package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnTimeslotUpdateRequest {

    @JsonProperty("return_id")
    private final String returnId;
    @JsonProperty("delivery_date_begin")
    private final OffsetDateTime deliveryDateBegin;
    @JsonProperty("delivery_date_end")
    private final OffsetDateTime deliveryDateEnd;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("changed_by")
    private final ReturnTimeslotChangeInitiator changedBy;
    @JsonProperty("comment")
    private final String comment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnTimeslotUpdateRequest(@JsonProperty("return_id") String returnId,
            @JsonProperty("delivery_date_begin") OffsetDateTime deliveryDateBegin,
            @JsonProperty("delivery_date_end") OffsetDateTime deliveryDateEnd,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("changed_by") ReturnTimeslotChangeInitiator changedBy,
            @JsonProperty("comment") String comment) {
        this.returnId = returnId;
        this.deliveryDateBegin = deliveryDateBegin;
        this.deliveryDateEnd = deliveryDateEnd;
        this.changedAt = changedAt;
        this.changedBy = changedBy;
        this.comment = comment;
    }

    public String returnId() {
        return this.returnId;
    }

    public OffsetDateTime deliveryDateBegin() {
        return this.deliveryDateBegin;
    }

    public OffsetDateTime deliveryDateEnd() {
        return this.deliveryDateEnd;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public ReturnTimeslotChangeInitiator changedBy() {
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
        if (!(obj instanceof ReturnTimeslotUpdateRequest)) {
            return false;
        }
        ReturnTimeslotUpdateRequest other = (ReturnTimeslotUpdateRequest) obj;
        return java.util.Objects.equals(this.returnId, other.returnId)
                && java.util.Objects.equals(this.deliveryDateBegin, other.deliveryDateBegin)
                && java.util.Objects.equals(this.deliveryDateEnd, other.deliveryDateEnd)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.changedBy, other.changedBy)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.returnId, this.deliveryDateBegin, this.deliveryDateEnd,
                this.changedAt, this.changedBy, this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnTimeslotUpdateRequest[")
                .append("returnId=").append(this.returnId)
                .append(", deliveryDateBegin=").append(this.deliveryDateBegin)
                .append(", deliveryDateEnd=").append(this.deliveryDateEnd)
                .append(", changedAt=").append(this.changedAt)
                .append(", changedBy=").append(this.changedBy)
                .append(", comment=").append(this.comment)
                .append(']').toString();
    }

    public void validate() {
        if (returnId == null) {
            throw new IllegalArgumentException("ReturnTimeslotUpdateRequest.returnId is required");
        }

        if (deliveryDateBegin == null) {
            throw new IllegalArgumentException("ReturnTimeslotUpdateRequest.deliveryDateBegin is required");
        }

        if (deliveryDateEnd == null) {
            throw new IllegalArgumentException("ReturnTimeslotUpdateRequest.deliveryDateEnd is required");
        }

        if (changedAt == null) {
            throw new IllegalArgumentException("ReturnTimeslotUpdateRequest.changedAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String returnId;
        private OffsetDateTime deliveryDateBegin;
        private OffsetDateTime deliveryDateEnd;
        private OffsetDateTime changedAt;
        private ReturnTimeslotChangeInitiator changedBy;
        private String comment;

        public Builder returnId(String value) {
            this.returnId = value;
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

        public Builder changedAt(OffsetDateTime value) {
            this.changedAt = value;
            return this;
        }

        public Builder changedBy(ReturnTimeslotChangeInitiator value) {
            this.changedBy = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public ReturnTimeslotUpdateRequest build() {
            return new ReturnTimeslotUpdateRequest(returnId, deliveryDateBegin, deliveryDateEnd, changedAt,
                    changedBy, comment);
        }
    }
}
