package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboGetResponse {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("shipment_date")
    private final String shipmentDate;
    @JsonProperty("status")
    private final ShipmentFboStatus status;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;
    @JsonProperty("items_version")
    private final Long itemsVersion;
    @JsonProperty("packages_version")
    private final Long packagesVersion;
    @JsonProperty("timeslot")
    private final ShipmentFboTimeslot timeslot;
    @JsonProperty("reservation_id")
    private final String reservationId;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "reservation_expires_at")
    private final OffsetDateTime reservationExpiresAt;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "reservation_package_types")
    private final List<ShipmentFboPackageType> reservationPackageTypes;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "reservation_nested_packages")
    private final Boolean reservationNestedPackages;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "reservation_package_counts")
    private final List<ShipmentFboPackageCount> reservationPackageCounts;
    @JsonProperty("pass")
    private final ShipmentFboPass pass;
    @JsonProperty("pass_edit_until")
    private final OffsetDateTime passEditUntil;
    @JsonProperty("planned_qty_items")
    private final Integer plannedQtyItems;
    @JsonProperty("packed_qty_items")
    private final Integer packedQtyItems;
    @JsonProperty("is_fully_packed")
    private final Boolean isFullyPacked;
    @JsonProperty("accepted_qty_items")
    private final Integer acceptedQtyItems;
    @JsonProperty("planned_qty_packages")
    private final Integer plannedQtyPackages;
    @JsonProperty("accepted_qty_packages")
    private final Integer acceptedQtyPackages;
    @JsonProperty("items")
    private final List<ShipmentFboItem> items;
    @JsonProperty("packages")
    private final List<ShipmentFboPackage> packages;
    @JsonProperty("errors")
    private final List<ShipmentGetFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboGetResponse(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("shipment_date") String shipmentDate,
            @JsonProperty("status") ShipmentFboStatus status,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt,
            @JsonProperty("items_version") Long itemsVersion,
            @JsonProperty("packages_version") Long packagesVersion,
            @JsonProperty("timeslot") ShipmentFboTimeslot timeslot,
            @JsonProperty("reservation_id") String reservationId,
            @JsonProperty("reservation_expires_at") OffsetDateTime reservationExpiresAt,
            @JsonProperty("reservation_package_types") List<ShipmentFboPackageType> reservationPackageTypes,
            @JsonProperty("reservation_nested_packages") Boolean reservationNestedPackages,
            @JsonProperty("reservation_package_counts") List<ShipmentFboPackageCount> reservationPackageCounts,
            @JsonProperty("pass") ShipmentFboPass pass,
            @JsonProperty("pass_edit_until") OffsetDateTime passEditUntil,
            @JsonProperty("planned_qty_items") Integer plannedQtyItems,
            @JsonProperty("packed_qty_items") Integer packedQtyItems,
            @JsonProperty("is_fully_packed") Boolean isFullyPacked,
            @JsonProperty("accepted_qty_items") Integer acceptedQtyItems,
            @JsonProperty("planned_qty_packages") Integer plannedQtyPackages,
            @JsonProperty("accepted_qty_packages") Integer acceptedQtyPackages,
            @JsonProperty("items") List<ShipmentFboItem> items,
            @JsonProperty("packages") List<ShipmentFboPackage> packages,
            @JsonProperty("errors") List<ShipmentGetFieldError> errors) {
        this.shipmentId = shipmentId;
        this.marketLocationId = marketLocationId;
        this.shipmentDate = shipmentDate;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.itemsVersion = itemsVersion;
        this.packagesVersion = packagesVersion;
        this.timeslot = timeslot;
        this.reservationId = reservationId;
        this.reservationExpiresAt = reservationExpiresAt;
        this.reservationPackageTypes = reservationPackageTypes;
        this.reservationNestedPackages = reservationNestedPackages;
        this.reservationPackageCounts = reservationPackageCounts;
        this.pass = pass;
        this.passEditUntil = passEditUntil;
        this.plannedQtyItems = plannedQtyItems;
        this.packedQtyItems = packedQtyItems;
        this.isFullyPacked = isFullyPacked;
        this.acceptedQtyItems = acceptedQtyItems;
        this.plannedQtyPackages = plannedQtyPackages;
        this.acceptedQtyPackages = acceptedQtyPackages;
        this.items = items;
        this.packages = packages;
        this.errors = errors;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public String shipmentDate() {
        return this.shipmentDate;
    }

    public ShipmentFboStatus status() {
        return this.status;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    public Long itemsVersion() {
        return this.itemsVersion;
    }

    public Long packagesVersion() {
        return this.packagesVersion;
    }

    public ShipmentFboTimeslot timeslot() {
        return this.timeslot;
    }

    public String reservationId() {
        return this.reservationId;
    }

    public OffsetDateTime reservationExpiresAt() {
        return this.reservationExpiresAt;
    }

    public List<ShipmentFboPackageType> reservationPackageTypes() {
        return this.reservationPackageTypes;
    }

    public Boolean reservationNestedPackages() {
        return this.reservationNestedPackages;
    }

    public List<ShipmentFboPackageCount> reservationPackageCounts() {
        return this.reservationPackageCounts;
    }

    public ShipmentFboPass pass() {
        return this.pass;
    }

    public OffsetDateTime passEditUntil() {
        return this.passEditUntil;
    }

    public Integer plannedQtyItems() {
        return this.plannedQtyItems;
    }

    public Integer packedQtyItems() {
        return this.packedQtyItems;
    }

    public Boolean isFullyPacked() {
        return this.isFullyPacked;
    }

    public Integer acceptedQtyItems() {
        return this.acceptedQtyItems;
    }

    public Integer plannedQtyPackages() {
        return this.plannedQtyPackages;
    }

    public Integer acceptedQtyPackages() {
        return this.acceptedQtyPackages;
    }

    public List<ShipmentFboItem> items() {
        return this.items;
    }

    public List<ShipmentFboPackage> packages() {
        return this.packages;
    }

    public List<ShipmentGetFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboGetResponse)) {
            return false;
        }
        ShipmentFboGetResponse other = (ShipmentFboGetResponse) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.shipmentDate, other.shipmentDate)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.itemsVersion, other.itemsVersion)
                && java.util.Objects.equals(this.packagesVersion, other.packagesVersion)
                && java.util.Objects.equals(this.timeslot, other.timeslot)
                && java.util.Objects.equals(this.reservationId, other.reservationId)
                && java.util.Objects.equals(this.reservationExpiresAt, other.reservationExpiresAt)
                && java.util.Objects.equals(this.reservationPackageTypes, other.reservationPackageTypes)
                && java.util.Objects.equals(this.reservationNestedPackages, other.reservationNestedPackages)
                && java.util.Objects.equals(this.reservationPackageCounts, other.reservationPackageCounts)
                && java.util.Objects.equals(this.pass, other.pass)
                && java.util.Objects.equals(this.passEditUntil, other.passEditUntil)
                && java.util.Objects.equals(this.plannedQtyItems, other.plannedQtyItems)
                && java.util.Objects.equals(this.packedQtyItems, other.packedQtyItems)
                && java.util.Objects.equals(this.isFullyPacked, other.isFullyPacked)
                && java.util.Objects.equals(this.acceptedQtyItems, other.acceptedQtyItems)
                && java.util.Objects.equals(this.plannedQtyPackages, other.plannedQtyPackages)
                && java.util.Objects.equals(this.acceptedQtyPackages, other.acceptedQtyPackages)
                && java.util.Objects.equals(this.items, other.items)
                && java.util.Objects.equals(this.packages, other.packages)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.marketLocationId, this.shipmentDate, this.status,
                this.createdAt, this.updatedAt, this.itemsVersion, this.packagesVersion, this.timeslot,
                this.reservationId, this.reservationExpiresAt, this.reservationPackageTypes,
                this.reservationNestedPackages, this.reservationPackageCounts, this.pass, this.passEditUntil,
                this.plannedQtyItems, this.packedQtyItems, this.isFullyPacked, this.acceptedQtyItems,
                this.plannedQtyPackages, this.acceptedQtyPackages, this.items, this.packages, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboGetResponse[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(", shipmentDate=").append(this.shipmentDate)
                .append(", status=").append(this.status)
                .append(", createdAt=").append(this.createdAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(", itemsVersion=").append(this.itemsVersion)
                .append(", packagesVersion=").append(this.packagesVersion)
                .append(", timeslot=").append(this.timeslot)
                .append(", reservationId=").append(this.reservationId)
                .append(", reservationExpiresAt=").append(this.reservationExpiresAt)
                .append(", reservationPackageTypes=").append(this.reservationPackageTypes)
                .append(", reservationNestedPackages=").append(this.reservationNestedPackages)
                .append(", reservationPackageCounts=").append(this.reservationPackageCounts)
                .append(", pass=").append(this.pass)
                .append(", passEditUntil=").append(this.passEditUntil)
                .append(", plannedQtyItems=").append(this.plannedQtyItems)
                .append(", packedQtyItems=").append(this.packedQtyItems)
                .append(", isFullyPacked=").append(this.isFullyPacked)
                .append(", acceptedQtyItems=").append(this.acceptedQtyItems)
                .append(", plannedQtyPackages=").append(this.plannedQtyPackages)
                .append(", acceptedQtyPackages=").append(this.acceptedQtyPackages)
                .append(", items=").append(this.items)
                .append(", packages=").append(this.packages)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");
    private static final BigDecimal BOUND_1 = new BigDecimal("0");

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentFboGetResponse.shipmentId is required");
        }

        if (itemsVersion != null && BigDecimal.valueOf(itemsVersion.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("itemsVersion minimum 0");
        }

        if (packagesVersion != null
                && BigDecimal.valueOf(packagesVersion.longValue()).compareTo(BOUND_1) < 0) {
            throw new IllegalArgumentException("packagesVersion minimum 0");
        }

        if (timeslot != null) {
            timeslot.validate();
        }

        if (reservationPackageCounts != null) {
            for (var item2 : reservationPackageCounts) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pass != null) {
            pass.validate();
        }

        if (items != null) {
            for (var item2 : items) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (packages != null) {
            for (var item2 : packages) {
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
        private String shipmentDate;
        private ShipmentFboStatus status;
        private OffsetDateTime createdAt;
        private OffsetDateTime updatedAt;
        private Long itemsVersion;
        private Long packagesVersion;
        private ShipmentFboTimeslot timeslot;
        private String reservationId;
        private OffsetDateTime reservationExpiresAt;
        private List<ShipmentFboPackageType> reservationPackageTypes;
        private Boolean reservationNestedPackages;
        private List<ShipmentFboPackageCount> reservationPackageCounts;
        private ShipmentFboPass pass;
        private OffsetDateTime passEditUntil;
        private Integer plannedQtyItems;
        private Integer packedQtyItems;
        private Boolean isFullyPacked;
        private Integer acceptedQtyItems;
        private Integer plannedQtyPackages;
        private Integer acceptedQtyPackages;
        private List<ShipmentFboItem> items;
        private List<ShipmentFboPackage> packages;
        private List<ShipmentGetFieldError> errors;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder shipmentDate(String value) {
            this.shipmentDate = value;
            return this;
        }

        public Builder status(ShipmentFboStatus value) {
            this.status = value;
            return this;
        }

        public Builder createdAt(OffsetDateTime value) {
            this.createdAt = value;
            return this;
        }

        public Builder updatedAt(OffsetDateTime value) {
            this.updatedAt = value;
            return this;
        }

        public Builder itemsVersion(Long value) {
            this.itemsVersion = value;
            return this;
        }

        public Builder packagesVersion(Long value) {
            this.packagesVersion = value;
            return this;
        }

        public Builder timeslot(ShipmentFboTimeslot value) {
            this.timeslot = value;
            return this;
        }

        public Builder reservationId(String value) {
            this.reservationId = value;
            return this;
        }

        public Builder reservationExpiresAt(OffsetDateTime value) {
            this.reservationExpiresAt = value;
            return this;
        }

        public Builder reservationPackageTypes(List<ShipmentFboPackageType> value) {
            this.reservationPackageTypes = value;
            return this;
        }

        public Builder reservationNestedPackages(Boolean value) {
            this.reservationNestedPackages = value;
            return this;
        }

        public Builder reservationPackageCounts(List<ShipmentFboPackageCount> value) {
            this.reservationPackageCounts = value;
            return this;
        }

        public Builder pass(ShipmentFboPass value) {
            this.pass = value;
            return this;
        }

        public Builder passEditUntil(OffsetDateTime value) {
            this.passEditUntil = value;
            return this;
        }

        public Builder plannedQtyItems(Integer value) {
            this.plannedQtyItems = value;
            return this;
        }

        public Builder packedQtyItems(Integer value) {
            this.packedQtyItems = value;
            return this;
        }

        public Builder isFullyPacked(Boolean value) {
            this.isFullyPacked = value;
            return this;
        }

        public Builder acceptedQtyItems(Integer value) {
            this.acceptedQtyItems = value;
            return this;
        }

        public Builder plannedQtyPackages(Integer value) {
            this.plannedQtyPackages = value;
            return this;
        }

        public Builder acceptedQtyPackages(Integer value) {
            this.acceptedQtyPackages = value;
            return this;
        }

        public Builder items(List<ShipmentFboItem> value) {
            this.items = value;
            return this;
        }

        public Builder packages(List<ShipmentFboPackage> value) {
            this.packages = value;
            return this;
        }

        public Builder errors(List<ShipmentGetFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentFboGetResponse build() {
            return new ShipmentFboGetResponse(shipmentId, marketLocationId, shipmentDate, status, createdAt,
                    updatedAt, itemsVersion, packagesVersion, timeslot, reservationId, reservationExpiresAt,
                    reservationPackageTypes, reservationNestedPackages, reservationPackageCounts, pass,
                    passEditUntil, plannedQtyItems, packedQtyItems, isFullyPacked, acceptedQtyItems,
                    plannedQtyPackages, acceptedQtyPackages, items, packages, errors);
        }
    }
}
