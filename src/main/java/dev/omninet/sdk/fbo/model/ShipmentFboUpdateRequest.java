package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboUpdateRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("items_version")
    private final Long itemsVersion;
    @JsonProperty("items")
    private final List<ShipmentFboItemInput> items;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboUpdateRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("items_version") Long itemsVersion,
            @JsonProperty("items") List<ShipmentFboItemInput> items) {
        this.shipmentId = shipmentId;
        this.itemsVersion = itemsVersion;
        this.items = items;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public Long itemsVersion() {
        return this.itemsVersion;
    }

    public List<ShipmentFboItemInput> items() {
        return this.items;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboUpdateRequest)) {
            return false;
        }
        ShipmentFboUpdateRequest other = (ShipmentFboUpdateRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.itemsVersion, other.itemsVersion)
                && java.util.Objects.equals(this.items, other.items);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.itemsVersion, this.items);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboUpdateRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", itemsVersion=").append(this.itemsVersion)
                .append(", items=").append(this.items)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentFboUpdateRequest.shipmentId is required");
        }

        if (itemsVersion == null) {
            throw new IllegalArgumentException("ShipmentFboUpdateRequest.itemsVersion is required");
        }
        if (itemsVersion != null && BigDecimal.valueOf(itemsVersion.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("itemsVersion minimum 0");
        }

        if (items == null) {
            throw new IllegalArgumentException("ShipmentFboUpdateRequest.items is required");
        }
        if (items != null && items.size() < 1) {
            throw new IllegalArgumentException("items minItems 1");
        }
        if (items != null) {
            for (var item2 : items) {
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
        private Long itemsVersion;
        private List<ShipmentFboItemInput> items;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder itemsVersion(Long value) {
            this.itemsVersion = value;
            return this;
        }

        public Builder items(List<ShipmentFboItemInput> value) {
            this.items = value;
            return this;
        }

        public ShipmentFboUpdateRequest build() {
            return new ShipmentFboUpdateRequest(shipmentId, itemsVersion, items);
        }
    }
}
