package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnStatusHistory {

    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("status")
    private final ReturnStatus status;
    @JsonProperty("changed_by")
    private final ReturnStatusHistoryInitiator changedBy;
    @JsonProperty("comment")
    private final String comment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnStatusHistory(@JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("status") ReturnStatus status,
            @JsonProperty("changed_by") ReturnStatusHistoryInitiator changedBy,
            @JsonProperty("comment") String comment) {
        this.changedAt = changedAt;
        this.status = status;
        this.changedBy = changedBy;
        this.comment = comment;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public ReturnStatus status() {
        return this.status;
    }

    public ReturnStatusHistoryInitiator changedBy() {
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
        if (!(obj instanceof ReturnStatusHistory)) {
            return false;
        }
        ReturnStatusHistory other = (ReturnStatusHistory) obj;
        return java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.changedBy, other.changedBy)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.changedAt, this.status, this.changedBy, this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnStatusHistory[")
                .append("changedAt=").append(this.changedAt)
                .append(", status=").append(this.status)
                .append(", changedBy=").append(this.changedBy)
                .append(", comment=").append(this.comment)
                .append(']').toString();
    }

    public void validate() {
        if (changedAt == null) {
            throw new IllegalArgumentException("ReturnStatusHistory.changedAt is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("ReturnStatusHistory.status is required");
        }

        if (changedBy == null) {
            throw new IllegalArgumentException("ReturnStatusHistory.changedBy is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OffsetDateTime changedAt;
        private ReturnStatus status;
        private ReturnStatusHistoryInitiator changedBy;
        private String comment;

        public Builder changedAt(OffsetDateTime value) {
            this.changedAt = value;
            return this;
        }

        public Builder status(ReturnStatus value) {
            this.status = value;
            return this;
        }

        public Builder changedBy(ReturnStatusHistoryInitiator value) {
            this.changedBy = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public ReturnStatusHistory build() {
            return new ReturnStatusHistory(changedAt, status, changedBy, comment);
        }
    }
}
