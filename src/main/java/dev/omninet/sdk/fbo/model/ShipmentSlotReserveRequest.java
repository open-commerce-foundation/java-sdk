package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentSlotReserveRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("timeslot")
    private final ShipmentFboTimeslot timeslot;
    @JsonProperty("replace_reservation_id")
    private final String replaceReservationId;
    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("package_types")
    private final List<ShipmentFboPackageType> packageTypes;
    @JsonProperty("nested_packages")
    private final Boolean nestedPackages;
    @JsonProperty("package_counts")
    private final List<ShipmentFboPackageCount> packageCounts;
    @JsonProperty("idempotency_key")
    private final String idempotencyKey;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentSlotReserveRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("timeslot") ShipmentFboTimeslot timeslot,
            @JsonProperty("replace_reservation_id") String replaceReservationId,
            @JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("package_types") List<ShipmentFboPackageType> packageTypes,
            @JsonProperty("nested_packages") Boolean nestedPackages,
            @JsonProperty("package_counts") List<ShipmentFboPackageCount> packageCounts,
            @JsonProperty("idempotency_key") String idempotencyKey) {
        this.shipmentId = shipmentId;
        this.timeslot = timeslot;
        this.replaceReservationId = replaceReservationId;
        this.marketLocationId = marketLocationId;
        this.packageTypes = packageTypes;
        this.nestedPackages = nestedPackages;
        this.packageCounts = packageCounts;
        this.idempotencyKey = idempotencyKey;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public ShipmentFboTimeslot timeslot() {
        return this.timeslot;
    }

    public String replaceReservationId() {
        return this.replaceReservationId;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public List<ShipmentFboPackageType> packageTypes() {
        return this.packageTypes;
    }

    public Boolean nestedPackages() {
        return this.nestedPackages;
    }

    public List<ShipmentFboPackageCount> packageCounts() {
        return this.packageCounts;
    }

    public String idempotencyKey() {
        return this.idempotencyKey;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentSlotReserveRequest)) {
            return false;
        }
        ShipmentSlotReserveRequest other = (ShipmentSlotReserveRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.timeslot, other.timeslot)
                && java.util.Objects.equals(this.replaceReservationId, other.replaceReservationId)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.packageTypes, other.packageTypes)
                && java.util.Objects.equals(this.nestedPackages, other.nestedPackages)
                && java.util.Objects.equals(this.packageCounts, other.packageCounts)
                && java.util.Objects.equals(this.idempotencyKey, other.idempotencyKey);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.timeslot, this.replaceReservationId,
                this.marketLocationId, this.packageTypes, this.nestedPackages, this.packageCounts,
                this.idempotencyKey);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentSlotReserveRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", timeslot=").append(this.timeslot)
                .append(", replaceReservationId=").append(this.replaceReservationId)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(", packageTypes=").append(this.packageTypes)
                .append(", nestedPackages=").append(this.nestedPackages)
                .append(", packageCounts=").append(this.packageCounts)
                .append(", idempotencyKey=").append(this.idempotencyKey)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentSlotReserveRequest.shipmentId is required");
        }

        if (timeslot == null) {
            throw new IllegalArgumentException("ShipmentSlotReserveRequest.timeslot is required");
        }
        if (timeslot != null) {
            timeslot.validate();
        }

        if (packageTypes == null) {
            throw new IllegalArgumentException("ShipmentSlotReserveRequest.packageTypes is required");
        }
        if (packageTypes != null && packageTypes.size() < 1) {
            throw new IllegalArgumentException("packageTypes minItems 1");
        }
        if (packageTypes != null && new java.util.HashSet<>(packageTypes).size() != packageTypes.size()) {
            throw new IllegalArgumentException("packageTypes must contain unique items");
        }

        if (packageCounts != null && packageCounts.size() < 1) {
            throw new IllegalArgumentException("packageCounts minItems 1");
        }
        if (packageCounts != null && new java.util.HashSet<>(packageCounts).size() != packageCounts.size()) {
            throw new IllegalArgumentException("packageCounts must contain unique items");
        }
        if (packageCounts != null) {
            for (var item2 : packageCounts) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (idempotencyKey == null) {
            throw new IllegalArgumentException("ShipmentSlotReserveRequest.idempotencyKey is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;
        private ShipmentFboTimeslot timeslot;
        private String replaceReservationId;
        private String marketLocationId;
        private List<ShipmentFboPackageType> packageTypes;
        private Boolean nestedPackages;
        private List<ShipmentFboPackageCount> packageCounts;
        private String idempotencyKey;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder timeslot(ShipmentFboTimeslot value) {
            this.timeslot = value;
            return this;
        }

        public Builder replaceReservationId(String value) {
            this.replaceReservationId = value;
            return this;
        }

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder packageTypes(List<ShipmentFboPackageType> value) {
            this.packageTypes = value;
            return this;
        }

        public Builder nestedPackages(Boolean value) {
            this.nestedPackages = value;
            return this;
        }

        public Builder packageCounts(List<ShipmentFboPackageCount> value) {
            this.packageCounts = value;
            return this;
        }

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public ShipmentSlotReserveRequest build() {
            return new ShipmentSlotReserveRequest(shipmentId, timeslot, replaceReservationId,
                    marketLocationId, packageTypes, nestedPackages, packageCounts, idempotencyKey);
        }
    }
}
