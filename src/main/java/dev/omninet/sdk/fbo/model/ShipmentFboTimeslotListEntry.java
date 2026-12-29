package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboTimeslotListEntry {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("package_types")
    private final List<ShipmentFboPackageType> packageTypes;
    @JsonProperty("nested_packages")
    private final Boolean nestedPackages;
    @JsonProperty("package_counts")
    private final List<ShipmentFboPackageCount> packageCounts;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboTimeslotListEntry(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("package_types") List<ShipmentFboPackageType> packageTypes,
            @JsonProperty("nested_packages") Boolean nestedPackages,
            @JsonProperty("package_counts") List<ShipmentFboPackageCount> packageCounts) {
        this.shipmentId = shipmentId;
        this.packageTypes = packageTypes;
        this.nestedPackages = nestedPackages;
        this.packageCounts = packageCounts;
    }

    public String shipmentId() {
        return this.shipmentId;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboTimeslotListEntry)) {
            return false;
        }
        ShipmentFboTimeslotListEntry other = (ShipmentFboTimeslotListEntry) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.packageTypes, other.packageTypes)
                && java.util.Objects.equals(this.nestedPackages, other.nestedPackages)
                && java.util.Objects.equals(this.packageCounts, other.packageCounts);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.packageTypes, this.nestedPackages,
                this.packageCounts);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboTimeslotListEntry[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", packageTypes=").append(this.packageTypes)
                .append(", nestedPackages=").append(this.nestedPackages)
                .append(", packageCounts=").append(this.packageCounts)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentFboTimeslotListEntry.shipmentId is required");
        }

        if (packageTypes == null) {
            throw new IllegalArgumentException("ShipmentFboTimeslotListEntry.packageTypes is required");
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
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;
        private List<ShipmentFboPackageType> packageTypes;
        private Boolean nestedPackages;
        private List<ShipmentFboPackageCount> packageCounts;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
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

        public ShipmentFboTimeslotListEntry build() {
            return new ShipmentFboTimeslotListEntry(shipmentId, packageTypes, nestedPackages, packageCounts);
        }
    }
}
