package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderTrackingHistoryItem {

    @JsonProperty("status")
    private final String status;
    @JsonProperty("occurred_at")
    private final OffsetDateTime occurredAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderTrackingHistoryItem(@JsonProperty("status") String status,
            @JsonProperty("occurred_at") OffsetDateTime occurredAt) {
        this.status = status;
        this.occurredAt = occurredAt;
    }

    public String status() {
        return this.status;
    }

    public OffsetDateTime occurredAt() {
        return this.occurredAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderTrackingHistoryItem)) {
            return false;
        }
        CrossBorderTrackingHistoryItem other = (CrossBorderTrackingHistoryItem) obj;
        return java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.occurredAt, other.occurredAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.status, this.occurredAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderTrackingHistoryItem[")
                .append("status=").append(this.status)
                .append(", occurredAt=").append(this.occurredAt)
                .append(']').toString();
    }

    public void validate() {
        if (status == null) {
            throw new IllegalArgumentException("CrossBorderTrackingHistoryItem.status is required");
        }

        if (occurredAt == null) {
            throw new IllegalArgumentException("CrossBorderTrackingHistoryItem.occurredAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String status;
        private OffsetDateTime occurredAt;

        public Builder status(String value) {
            this.status = value;
            return this;
        }

        public Builder occurredAt(OffsetDateTime value) {
            this.occurredAt = value;
            return this;
        }

        public CrossBorderTrackingHistoryItem build() {
            return new CrossBorderTrackingHistoryItem(status, occurredAt);
        }
    }
}
