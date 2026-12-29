package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketFbs {

    @JsonProperty("is_active")
    private final Boolean isActive;
    @JsonProperty("acceptance_schedule")
    private final List<LocationMarketFbsWorkingSchedule> acceptanceSchedule;
    @JsonProperty("shipment_limits")
    private final LocationMarketFbsShipmentLimits shipmentLimits;
    @JsonProperty("acceptance_instructions")
    private final String acceptanceInstructions;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMarketFbs(@JsonProperty("is_active") Boolean isActive,
            @JsonProperty("acceptance_schedule") List<LocationMarketFbsWorkingSchedule> acceptanceSchedule,
            @JsonProperty("shipment_limits") LocationMarketFbsShipmentLimits shipmentLimits,
            @JsonProperty("acceptance_instructions") String acceptanceInstructions) {
        this.isActive = isActive;
        this.acceptanceSchedule = acceptanceSchedule;
        this.shipmentLimits = shipmentLimits;
        this.acceptanceInstructions = acceptanceInstructions;
    }

    public Boolean isActive() {
        return this.isActive;
    }

    public List<LocationMarketFbsWorkingSchedule> acceptanceSchedule() {
        return this.acceptanceSchedule;
    }

    public LocationMarketFbsShipmentLimits shipmentLimits() {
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
        if (!(obj instanceof LocationMarketFbs)) {
            return false;
        }
        LocationMarketFbs other = (LocationMarketFbs) obj;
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
        return new StringBuilder("LocationMarketFbs[")
                .append("isActive=").append(this.isActive)
                .append(", acceptanceSchedule=").append(this.acceptanceSchedule)
                .append(", shipmentLimits=").append(this.shipmentLimits)
                .append(", acceptanceInstructions=").append(this.acceptanceInstructions)
                .append(']').toString();
    }

    public void validate() {
        if (isActive == null) {
            throw new IllegalArgumentException("LocationMarketFbs.isActive is required");
        }

        if (acceptanceSchedule != null) {
            for (var item2 : acceptanceSchedule) {
                if (item2 != null) {
                    item2.validate();
                }
            }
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
        private List<LocationMarketFbsWorkingSchedule> acceptanceSchedule;
        private LocationMarketFbsShipmentLimits shipmentLimits;
        private String acceptanceInstructions;

        public Builder isActive(Boolean value) {
            this.isActive = value;
            return this;
        }

        public Builder acceptanceSchedule(List<LocationMarketFbsWorkingSchedule> value) {
            this.acceptanceSchedule = value;
            return this;
        }

        public Builder shipmentLimits(LocationMarketFbsShipmentLimits value) {
            this.shipmentLimits = value;
            return this;
        }

        public Builder acceptanceInstructions(String value) {
            this.acceptanceInstructions = value;
            return this;
        }

        public LocationMarketFbs build() {
            return new LocationMarketFbs(isActive, acceptanceSchedule, shipmentLimits,
                    acceptanceInstructions);
        }
    }
}
