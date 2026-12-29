package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboTimeslotListRequest {

    @JsonProperty("shipments")
    private final List<ShipmentFboTimeslotListEntry> shipments;
    @JsonProperty("market_location_ids")
    private final List<String> marketLocationIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboTimeslotListRequest(
            @JsonProperty("shipments") List<ShipmentFboTimeslotListEntry> shipments,
            @JsonProperty("market_location_ids") List<String> marketLocationIds) {
        this.shipments = shipments;
        this.marketLocationIds = marketLocationIds;
    }

    public List<ShipmentFboTimeslotListEntry> shipments() {
        return this.shipments;
    }

    public List<String> marketLocationIds() {
        return this.marketLocationIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboTimeslotListRequest)) {
            return false;
        }
        ShipmentFboTimeslotListRequest other = (ShipmentFboTimeslotListRequest) obj;
        return java.util.Objects.equals(this.shipments, other.shipments)
                && java.util.Objects.equals(this.marketLocationIds, other.marketLocationIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipments, this.marketLocationIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboTimeslotListRequest[")
                .append("shipments=").append(this.shipments)
                .append(", marketLocationIds=").append(this.marketLocationIds)
                .append(']').toString();
    }

    public void validate() {
        if (shipments == null) {
            throw new IllegalArgumentException("ShipmentFboTimeslotListRequest.shipments is required");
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

        if (marketLocationIds != null && marketLocationIds.size() > 10) {
            throw new IllegalArgumentException("marketLocationIds maxItems 10");
        }
        if (marketLocationIds != null
                && new java.util.HashSet<>(marketLocationIds).size() != marketLocationIds.size()) {
            throw new IllegalArgumentException("marketLocationIds must contain unique items");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ShipmentFboTimeslotListEntry> shipments;
        private List<String> marketLocationIds;

        public Builder shipments(List<ShipmentFboTimeslotListEntry> value) {
            this.shipments = value;
            return this;
        }

        public Builder marketLocationIds(List<String> value) {
            this.marketLocationIds = value;
            return this;
        }

        public ShipmentFboTimeslotListRequest build() {
            return new ShipmentFboTimeslotListRequest(shipments, marketLocationIds);
        }
    }
}
