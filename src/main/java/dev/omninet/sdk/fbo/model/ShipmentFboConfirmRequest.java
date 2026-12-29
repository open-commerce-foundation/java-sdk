package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboConfirmRequest {

    @JsonProperty("shipments")
    private final List<ShipmentFboConfirmEntry> shipments;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboConfirmRequest(@JsonProperty("shipments") List<ShipmentFboConfirmEntry> shipments) {
        this.shipments = shipments;
    }

    public List<ShipmentFboConfirmEntry> shipments() {
        return this.shipments;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboConfirmRequest)) {
            return false;
        }
        ShipmentFboConfirmRequest other = (ShipmentFboConfirmRequest) obj;
        return java.util.Objects.equals(this.shipments, other.shipments);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipments);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboConfirmRequest[")
                .append("shipments=").append(this.shipments)
                .append(']').toString();
    }

    public void validate() {
        if (shipments == null) {
            throw new IllegalArgumentException("ShipmentFboConfirmRequest.shipments is required");
        }
        if (shipments != null && shipments.size() < 1) {
            throw new IllegalArgumentException("shipments minItems 1");
        }
        if (shipments != null && shipments.size() > 50) {
            throw new IllegalArgumentException("shipments maxItems 50");
        }
        if (shipments != null) {
            for (var item2 : shipments) {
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

        private List<ShipmentFboConfirmEntry> shipments;

        public Builder shipments(List<ShipmentFboConfirmEntry> value) {
            this.shipments = value;
            return this;
        }

        public ShipmentFboConfirmRequest build() {
            return new ShipmentFboConfirmRequest(shipments);
        }
    }
}
