package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentCancelRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("reason")
    private final String reason;
    @JsonProperty("cancelled_by")
    private final OrdersFbsShipmentCancelRequestCancelledByValue cancelledBy;
    @JsonProperty("idempotency_key")
    private final String idempotencyKey;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentCancelRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("reason") String reason,
            @JsonProperty("cancelled_by") OrdersFbsShipmentCancelRequestCancelledByValue cancelledBy,
            @JsonProperty("idempotency_key") String idempotencyKey) {
        this.shipmentId = shipmentId;
        this.reason = reason;
        this.cancelledBy = cancelledBy;
        this.idempotencyKey = idempotencyKey;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public String reason() {
        return this.reason;
    }

    public OrdersFbsShipmentCancelRequestCancelledByValue cancelledBy() {
        return this.cancelledBy;
    }

    public String idempotencyKey() {
        return this.idempotencyKey;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentCancelRequest)) {
            return false;
        }
        OrdersFbsShipmentCancelRequest other = (OrdersFbsShipmentCancelRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.reason, other.reason)
                && java.util.Objects.equals(this.cancelledBy, other.cancelledBy)
                && java.util.Objects.equals(this.idempotencyKey, other.idempotencyKey);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.reason, this.cancelledBy, this.idempotencyKey);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentCancelRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", reason=").append(this.reason)
                .append(", cancelledBy=").append(this.cancelledBy)
                .append(", idempotencyKey=").append(this.idempotencyKey)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentCancelRequest.shipmentId is required");
        }

        if (reason == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentCancelRequest.reason is required");
        }

        if (idempotencyKey == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentCancelRequest.idempotencyKey is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;
        private String reason;
        private OrdersFbsShipmentCancelRequestCancelledByValue cancelledBy;
        private String idempotencyKey;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder reason(String value) {
            this.reason = value;
            return this;
        }

        public Builder cancelledBy(OrdersFbsShipmentCancelRequestCancelledByValue value) {
            this.cancelledBy = value;
            return this;
        }

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public OrdersFbsShipmentCancelRequest build() {
            return new OrdersFbsShipmentCancelRequest(shipmentId, reason, cancelledBy, idempotencyKey);
        }
    }
}
