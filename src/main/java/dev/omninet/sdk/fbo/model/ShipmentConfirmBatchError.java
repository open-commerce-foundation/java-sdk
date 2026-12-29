package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentConfirmBatchError {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("errors")
    private final List<ShipmentConfirmFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentConfirmBatchError(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("errors") List<ShipmentConfirmFieldError> errors) {
        this.shipmentId = shipmentId;
        this.errors = errors;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public List<ShipmentConfirmFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentConfirmBatchError)) {
            return false;
        }
        ShipmentConfirmBatchError other = (ShipmentConfirmBatchError) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentConfirmBatchError[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentConfirmBatchError.shipmentId is required");
        }

        if (errors == null) {
            throw new IllegalArgumentException("ShipmentConfirmBatchError.errors is required");
        }
        if (errors != null) {
            for (var item2 : errors) {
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

        private String shipmentId;
        private List<ShipmentConfirmFieldError> errors;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder errors(List<ShipmentConfirmFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentConfirmBatchError build() {
            return new ShipmentConfirmBatchError(shipmentId, errors);
        }
    }
}
