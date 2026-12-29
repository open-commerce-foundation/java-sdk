package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketConnection {

    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("market_location_name")
    private final String marketLocationName;
    @JsonProperty("is_active")
    private final Boolean isActive;
    @JsonProperty("shipment_limits")
    private final MarketLocationShipmentLimits shipmentLimits;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMarketConnection(@JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("market_location_name") String marketLocationName,
            @JsonProperty("is_active") Boolean isActive,
            @JsonProperty("shipment_limits") MarketLocationShipmentLimits shipmentLimits) {
        this.marketLocationId = marketLocationId;
        this.marketLocationName = marketLocationName;
        this.isActive = isActive;
        this.shipmentLimits = shipmentLimits;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public String marketLocationName() {
        return this.marketLocationName;
    }

    public Boolean isActive() {
        return this.isActive;
    }

    public MarketLocationShipmentLimits shipmentLimits() {
        return this.shipmentLimits;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationMarketConnection)) {
            return false;
        }
        LocationMarketConnection other = (LocationMarketConnection) obj;
        return java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.marketLocationName, other.marketLocationName)
                && java.util.Objects.equals(this.isActive, other.isActive)
                && java.util.Objects.equals(this.shipmentLimits, other.shipmentLimits);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.marketLocationId, this.marketLocationName, this.isActive,
                this.shipmentLimits);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMarketConnection[")
                .append("marketLocationId=").append(this.marketLocationId)
                .append(", marketLocationName=").append(this.marketLocationName)
                .append(", isActive=").append(this.isActive)
                .append(", shipmentLimits=").append(this.shipmentLimits)
                .append(']').toString();
    }

    public void validate() {
        if (marketLocationId == null) {
            throw new IllegalArgumentException("LocationMarketConnection.marketLocationId is required");
        }

        if (isActive == null) {
            throw new IllegalArgumentException("LocationMarketConnection.isActive is required");
        }

        if (shipmentLimits != null) {
            shipmentLimits.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String marketLocationId;
        private String marketLocationName;
        private Boolean isActive;
        private MarketLocationShipmentLimits shipmentLimits;

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder marketLocationName(String value) {
            this.marketLocationName = value;
            return this;
        }

        public Builder isActive(Boolean value) {
            this.isActive = value;
            return this;
        }

        public Builder shipmentLimits(MarketLocationShipmentLimits value) {
            this.shipmentLimits = value;
            return this;
        }

        public LocationMarketConnection build() {
            return new LocationMarketConnection(marketLocationId, marketLocationName, isActive,
                    shipmentLimits);
        }
    }
}
