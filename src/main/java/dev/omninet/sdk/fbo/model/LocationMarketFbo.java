package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketFbo {

    @JsonProperty("is_active")
    private final Boolean isActive;
    @JsonProperty("acceptance_schedule")
    private final List<LocationMarketWorkingSchedule> acceptanceSchedule;
    @JsonProperty("shipment_limits")
    private final LocationMarketShipmentLimits shipmentLimits;
    @JsonProperty("acceptance_instructions")
    private final String acceptanceInstructions;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMarketFbo(@JsonProperty("is_active") Boolean isActive,
            @JsonProperty("acceptance_schedule") List<LocationMarketWorkingSchedule> acceptanceSchedule,
            @JsonProperty("shipment_limits") LocationMarketShipmentLimits shipmentLimits,
            @JsonProperty("acceptance_instructions") String acceptanceInstructions) {
        this.isActive = isActive;
        this.acceptanceSchedule = acceptanceSchedule;
        this.shipmentLimits = shipmentLimits;
        this.acceptanceInstructions = acceptanceInstructions;
    }

    public Boolean isActive() {
        return this.isActive;
    }

    public List<LocationMarketWorkingSchedule> acceptanceSchedule() {
        return this.acceptanceSchedule;
    }

    public LocationMarketShipmentLimits shipmentLimits() {
        return this.shipmentLimits;
    }

    public String acceptanceInstructions() {
        return this.acceptanceInstructions;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationMarketFbo)) {
            return false;
        }
        LocationMarketFbo other = (LocationMarketFbo) obj;
        return java.util.Objects.equals(this.isActive, other.isActive)
                && java.util.Objects.equals(this.acceptanceSchedule, other.acceptanceSchedule)
                && java.util.Objects.equals(this.shipmentLimits, other.shipmentLimits)
                && java.util.Objects.equals(this.acceptanceInstructions, other.acceptanceInstructions);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.isActive, this.acceptanceSchedule, this.shipmentLimits,
                this.acceptanceInstructions);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMarketFbo[")
                .append("isActive=").append(this.isActive)
                .append(", acceptanceSchedule=").append(this.acceptanceSchedule)
                .append(", shipmentLimits=").append(this.shipmentLimits)
                .append(", acceptanceInstructions=").append(this.acceptanceInstructions)
                .append(']').toString();
    }

    public void validate() {
        if (isActive == null) {
            throw new IllegalArgumentException("LocationMarketFbo.isActive is required");
        }

        if (acceptanceSchedule != null) {
            for (var item2 : acceptanceSchedule) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (shipmentLimits == null) {
            throw new IllegalArgumentException("LocationMarketFbo.shipmentLimits is required");
        }
        if (shipmentLimits != null) {
            shipmentLimits.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean isActive;
        private List<LocationMarketWorkingSchedule> acceptanceSchedule;
        private LocationMarketShipmentLimits shipmentLimits;
        private String acceptanceInstructions;

        public Builder isActive(Boolean value) {
            this.isActive = value;
            return this;
        }

        public Builder acceptanceSchedule(List<LocationMarketWorkingSchedule> value) {
            this.acceptanceSchedule = value;
            return this;
        }

        public Builder shipmentLimits(LocationMarketShipmentLimits value) {
            this.shipmentLimits = value;
            return this;
        }

        public Builder acceptanceInstructions(String value) {
            this.acceptanceInstructions = value;
            return this;
        }

        public LocationMarketFbo build() {
            return new LocationMarketFbo(isActive, acceptanceSchedule, shipmentLimits,
                    acceptanceInstructions);
        }
    }
}
