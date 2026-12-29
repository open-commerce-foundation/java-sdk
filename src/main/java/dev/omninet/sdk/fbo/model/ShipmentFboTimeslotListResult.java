package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboTimeslotListResult {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("timeslots")
    private final List<ShipmentFboTimeslot> timeslots;
    @JsonProperty("errors")
    private final List<ShipmentTimeslotListFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboTimeslotListResult(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("timeslots") List<ShipmentFboTimeslot> timeslots,
            @JsonProperty("errors") List<ShipmentTimeslotListFieldError> errors) {
        this.shipmentId = shipmentId;
        this.marketLocationId = marketLocationId;
        this.timeslots = timeslots;
        this.errors = errors;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public List<ShipmentFboTimeslot> timeslots() {
        return this.timeslots;
    }

    public List<ShipmentTimeslotListFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboTimeslotListResult)) {
            return false;
        }
        ShipmentFboTimeslotListResult other = (ShipmentFboTimeslotListResult) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.timeslots, other.timeslots)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.marketLocationId, this.timeslots, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboTimeslotListResult[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(", timeslots=").append(this.timeslots)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentFboTimeslotListResult.shipmentId is required");
        }

        if (timeslots != null) {
            for (var item2 : timeslots) {
                if (item2 != null) {
                    item2.validate();
                }
            }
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
        private String marketLocationId;
        private List<ShipmentFboTimeslot> timeslots;
        private List<ShipmentTimeslotListFieldError> errors;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder timeslots(List<ShipmentFboTimeslot> value) {
            this.timeslots = value;
            return this;
        }

        public Builder errors(List<ShipmentTimeslotListFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentFboTimeslotListResult build() {
            return new ShipmentFboTimeslotListResult(shipmentId, marketLocationId, timeslots, errors);
        }
    }
}
