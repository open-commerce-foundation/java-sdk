package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentLabelGetResponse {

    @JsonProperty("label")
    private final OrdersFbsShipmentLabelDocument label;
    @JsonProperty("failed")
    private final OrdersFbsShipmentLabelGetFailed failed;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentLabelGetResponse(@JsonProperty("label") OrdersFbsShipmentLabelDocument label,
            @JsonProperty("failed") OrdersFbsShipmentLabelGetFailed failed) {
        this.label = label;
        this.failed = failed;
    }

    public OrdersFbsShipmentLabelDocument label() {
        return this.label;
    }

    public OrdersFbsShipmentLabelGetFailed failed() {
        return this.failed;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentLabelGetResponse)) {
            return false;
        }
        OrdersFbsShipmentLabelGetResponse other = (OrdersFbsShipmentLabelGetResponse) obj;
        return java.util.Objects.equals(this.label, other.label)
                && java.util.Objects.equals(this.failed, other.failed);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.label, this.failed);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentLabelGetResponse[")
                .append("label=").append(this.label)
                .append(", failed=").append(this.failed)
                .append(']').toString();
    }

    public void validate() {
        if (label != null) {
            label.validate();
        }

        if (failed != null) {
            failed.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OrdersFbsShipmentLabelDocument label;
        private OrdersFbsShipmentLabelGetFailed failed;

        public Builder label(OrdersFbsShipmentLabelDocument value) {
            this.label = value;
            return this;
        }

        public Builder failed(OrdersFbsShipmentLabelGetFailed value) {
            this.failed = value;
            return this;
        }

        public OrdersFbsShipmentLabelGetResponse build() {
            return new OrdersFbsShipmentLabelGetResponse(label, failed);
        }
    }
}
