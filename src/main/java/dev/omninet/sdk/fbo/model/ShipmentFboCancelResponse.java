package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboCancelResponse {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("status")
    private final ShipmentFboCancelResponseStatusValue status;
    @JsonProperty("cancelled_at")
    private final OffsetDateTime cancelledAt;
    @JsonProperty("errors")
    private final List<ShipmentCancelFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboCancelResponse(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("status") ShipmentFboCancelResponseStatusValue status,
            @JsonProperty("cancelled_at") OffsetDateTime cancelledAt,
            @JsonProperty("errors") List<ShipmentCancelFieldError> errors) {
        this.shipmentId = shipmentId;
        this.status = status;
        this.cancelledAt = cancelledAt;
        this.errors = errors;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public ShipmentFboCancelResponseStatusValue status() {
        return this.status;
    }

    public OffsetDateTime cancelledAt() {
        return this.cancelledAt;
    }

    public List<ShipmentCancelFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboCancelResponse)) {
            return false;
        }
        ShipmentFboCancelResponse other = (ShipmentFboCancelResponse) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.cancelledAt, other.cancelledAt)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.status, this.cancelledAt, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboCancelResponse[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", status=").append(this.status)
                .append(", cancelledAt=").append(this.cancelledAt)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentFboCancelResponse.shipmentId is required");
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
        private ShipmentFboCancelResponseStatusValue status;
        private OffsetDateTime cancelledAt;
        private List<ShipmentCancelFieldError> errors;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder status(ShipmentFboCancelResponseStatusValue value) {
            this.status = value;
            return this;
        }

        public Builder cancelledAt(OffsetDateTime value) {
            this.cancelledAt = value;
            return this;
        }

        public Builder errors(List<ShipmentCancelFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentFboCancelResponse build() {
            return new ShipmentFboCancelResponse(shipmentId, status, cancelledAt, errors);
        }
    }
}
