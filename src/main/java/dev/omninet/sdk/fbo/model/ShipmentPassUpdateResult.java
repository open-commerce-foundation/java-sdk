package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentPassUpdateResult {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("pass_edit_until")
    private final OffsetDateTime passEditUntil;
    @JsonProperty("pass_required")
    private final Boolean passRequired;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentPassUpdateResult(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("pass_edit_until") OffsetDateTime passEditUntil,
            @JsonProperty("pass_required") Boolean passRequired) {
        this.shipmentId = shipmentId;
        this.passEditUntil = passEditUntil;
        this.passRequired = passRequired;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public OffsetDateTime passEditUntil() {
        return this.passEditUntil;
    }

    public Boolean passRequired() {
        return this.passRequired;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentPassUpdateResult)) {
            return false;
        }
        ShipmentPassUpdateResult other = (ShipmentPassUpdateResult) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.passEditUntil, other.passEditUntil)
                && java.util.Objects.equals(this.passRequired, other.passRequired);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.passEditUntil, this.passRequired);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentPassUpdateResult[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", passEditUntil=").append(this.passEditUntil)
                .append(", passRequired=").append(this.passRequired)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentPassUpdateResult.shipmentId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;
        private OffsetDateTime passEditUntil;
        private Boolean passRequired;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder passEditUntil(OffsetDateTime value) {
            this.passEditUntil = value;
            return this;
        }

        public Builder passRequired(Boolean value) {
            this.passRequired = value;
            return this;
        }

        public ShipmentPassUpdateResult build() {
            return new ShipmentPassUpdateResult(shipmentId, passEditUntil, passRequired);
        }
    }
}
