package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderTrackingGetRequest {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("tracking_number")
    private final String trackingNumber;
    @JsonProperty("include_history")
    private final Boolean includeHistory;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderTrackingGetRequest(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("tracking_number") String trackingNumber,
            @JsonProperty("include_history") Boolean includeHistory) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.trackingNumber = trackingNumber;
        this.includeHistory = includeHistory;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public String trackingNumber() {
        return this.trackingNumber;
    }

    public Boolean includeHistory() {
        return this.includeHistory;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderTrackingGetRequest)) {
            return false;
        }
        CrossBorderTrackingGetRequest other = (CrossBorderTrackingGetRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.trackingNumber, other.trackingNumber)
                && java.util.Objects.equals(this.includeHistory, other.includeHistory);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.trackingNumber,
                this.includeHistory);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderTrackingGetRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", trackingNumber=").append(this.trackingNumber)
                .append(", includeHistory=").append(this.includeHistory)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("CrossBorderTrackingGetRequest.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("CrossBorderTrackingGetRequest.clientOrderId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String clientOrderId;
        private String trackingNumber;
        private Boolean includeHistory;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder trackingNumber(String value) {
            this.trackingNumber = value;
            return this;
        }

        public Builder includeHistory(Boolean value) {
            this.includeHistory = value;
            return this;
        }

        public CrossBorderTrackingGetRequest build() {
            return new CrossBorderTrackingGetRequest(merchantOrderId, clientOrderId, trackingNumber,
                    includeHistory);
        }
    }
}
