package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboGetRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboGetRequest(@JsonProperty("shipment_id") String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboGetRequest)) {
            return false;
        }
        ShipmentFboGetRequest other = (ShipmentFboGetRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboGetRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentFboGetRequest.shipmentId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public ShipmentFboGetRequest build() {
            return new ShipmentFboGetRequest(shipmentId);
        }
    }
}
