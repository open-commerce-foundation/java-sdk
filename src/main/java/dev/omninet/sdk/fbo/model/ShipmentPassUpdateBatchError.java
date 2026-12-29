package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentPassUpdateBatchError {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("errors")
    private final List<ShipmentPassUpdateFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentPassUpdateBatchError(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("errors") List<ShipmentPassUpdateFieldError> errors) {
        this.shipmentId = shipmentId;
        this.errors = errors;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public List<ShipmentPassUpdateFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentPassUpdateBatchError)) {
            return false;
        }
        ShipmentPassUpdateBatchError other = (ShipmentPassUpdateBatchError) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentPassUpdateBatchError[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentPassUpdateBatchError.shipmentId is required");
        }

        if (errors == null) {
            throw new IllegalArgumentException("ShipmentPassUpdateBatchError.errors is required");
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
        private List<ShipmentPassUpdateFieldError> errors;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder errors(List<ShipmentPassUpdateFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentPassUpdateBatchError build() {
            return new ShipmentPassUpdateBatchError(shipmentId, errors);
        }
    }
}
