package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboCancelRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("reason")
    private final String reason;
    @JsonProperty("cancelled_by")
    private final ShipmentFboCancelledBy cancelledBy;
    @JsonProperty("idempotency_key")
    private final String idempotencyKey;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboCancelRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("reason") String reason,
            @JsonProperty("cancelled_by") ShipmentFboCancelledBy cancelledBy,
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

    public ShipmentFboCancelledBy cancelledBy() {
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
        if (!(obj instanceof ShipmentFboCancelRequest)) {
            return false;
        }
        ShipmentFboCancelRequest other = (ShipmentFboCancelRequest) obj;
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
        return new StringBuilder("ShipmentFboCancelRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", reason=").append(this.reason)
                .append(", cancelledBy=").append(this.cancelledBy)
                .append(", idempotencyKey=").append(this.idempotencyKey)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentFboCancelRequest.shipmentId is required");
        }

        if (reason == null) {
            throw new IllegalArgumentException("ShipmentFboCancelRequest.reason is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;
        private String reason;
        private ShipmentFboCancelledBy cancelledBy;
        private String idempotencyKey;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder reason(String value) {
            this.reason = value;
            return this;
        }

        public Builder cancelledBy(ShipmentFboCancelledBy value) {
            this.cancelledBy = value;
            return this;
        }

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public ShipmentFboCancelRequest build() {
            return new ShipmentFboCancelRequest(shipmentId, reason, cancelledBy, idempotencyKey);
        }
    }
}
