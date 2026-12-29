package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderTrackingParcel {

    @JsonProperty("tracking_number")
    private final String trackingNumber;
    @JsonProperty("status")
    private final String status;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;
    @JsonProperty("history")
    private final List<CrossBorderTrackingHistoryItem> history;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderTrackingParcel(@JsonProperty("tracking_number") String trackingNumber,
            @JsonProperty("status") String status,
            @JsonProperty("updated_at") OffsetDateTime updatedAt,
            @JsonProperty("history") List<CrossBorderTrackingHistoryItem> history) {
        this.trackingNumber = trackingNumber;
        this.status = status;
        this.updatedAt = updatedAt;
        this.history = history;
    }

    public String trackingNumber() {
        return this.trackingNumber;
    }

    public String status() {
        return this.status;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    public List<CrossBorderTrackingHistoryItem> history() {
        return this.history;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderTrackingParcel)) {
            return false;
        }
        CrossBorderTrackingParcel other = (CrossBorderTrackingParcel) obj;
        return java.util.Objects.equals(this.trackingNumber, other.trackingNumber)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.history, other.history);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.trackingNumber, this.status, this.updatedAt, this.history);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderTrackingParcel[")
                .append("trackingNumber=").append(this.trackingNumber)
                .append(", status=").append(this.status)
                .append(", updatedAt=").append(this.updatedAt)
                .append(", history=").append(this.history)
                .append(']').toString();
    }

    public void validate() {
        if (trackingNumber == null) {
            throw new IllegalArgumentException("CrossBorderTrackingParcel.trackingNumber is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("CrossBorderTrackingParcel.status is required");
        }

        if (updatedAt == null) {
            throw new IllegalArgumentException("CrossBorderTrackingParcel.updatedAt is required");
        }

        if (history != null) {
            for (var item2 : history) {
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

        private String trackingNumber;
        private String status;
        private OffsetDateTime updatedAt;
        private List<CrossBorderTrackingHistoryItem> history;

        public Builder trackingNumber(String value) {
            this.trackingNumber = value;
            return this;
        }

        public Builder status(String value) {
            this.status = value;
            return this;
        }

        public Builder updatedAt(OffsetDateTime value) {
            this.updatedAt = value;
            return this;
        }

        public Builder history(List<CrossBorderTrackingHistoryItem> value) {
            this.history = value;
            return this;
        }

        public CrossBorderTrackingParcel build() {
            return new CrossBorderTrackingParcel(trackingNumber, status, updatedAt, history);
        }
    }
}
