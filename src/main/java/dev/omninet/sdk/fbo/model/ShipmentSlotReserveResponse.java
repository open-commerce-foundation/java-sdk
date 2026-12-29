package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentSlotReserveResponse {

    @JsonProperty("reservation_id")
    private final String reservationId;
    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("timeslot")
    private final ShipmentFboTimeslot timeslot;
    @JsonProperty("package_types")
    private final List<ShipmentFboPackageType> packageTypes;
    @JsonProperty("nested_packages")
    private final Boolean nestedPackages;
    @JsonProperty("package_counts")
    private final List<ShipmentFboPackageCount> packageCounts;
    @JsonProperty("status")
    private final ShipmentSlotReserveResponseStatusValue status;
    @JsonProperty("reserved_at")
    private final OffsetDateTime reservedAt;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "expires_at")
    private final OffsetDateTime expiresAt;
    @JsonProperty("replaced_reservation_id")
    private final String replacedReservationId;
    @JsonProperty("errors")
    private final List<ShipmentSlotReserveFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentSlotReserveResponse(@JsonProperty("reservation_id") String reservationId,
            @JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("timeslot") ShipmentFboTimeslot timeslot,
            @JsonProperty("package_types") List<ShipmentFboPackageType> packageTypes,
            @JsonProperty("nested_packages") Boolean nestedPackages,
            @JsonProperty("package_counts") List<ShipmentFboPackageCount> packageCounts,
            @JsonProperty("status") ShipmentSlotReserveResponseStatusValue status,
            @JsonProperty("reserved_at") OffsetDateTime reservedAt,
            @JsonProperty("expires_at") OffsetDateTime expiresAt,
            @JsonProperty("replaced_reservation_id") String replacedReservationId,
            @JsonProperty("errors") List<ShipmentSlotReserveFieldError> errors) {
        this.reservationId = reservationId;
        this.marketLocationId = marketLocationId;
        this.shipmentId = shipmentId;
        this.timeslot = timeslot;
        this.packageTypes = packageTypes;
        this.nestedPackages = nestedPackages;
        this.packageCounts = packageCounts;
        this.status = status;
        this.reservedAt = reservedAt;
        this.expiresAt = expiresAt;
        this.replacedReservationId = replacedReservationId;
        this.errors = errors;
    }

    public String reservationId() {
        return this.reservationId;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public ShipmentFboTimeslot timeslot() {
        return this.timeslot;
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

    public ShipmentSlotReserveResponseStatusValue status() {
        return this.status;
    }

    public OffsetDateTime reservedAt() {
        return this.reservedAt;
    }

    public OffsetDateTime expiresAt() {
        return this.expiresAt;
    }

    public String replacedReservationId() {
        return this.replacedReservationId;
    }

    public List<ShipmentSlotReserveFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentSlotReserveResponse)) {
            return false;
        }
        ShipmentSlotReserveResponse other = (ShipmentSlotReserveResponse) obj;
        return java.util.Objects.equals(this.reservationId, other.reservationId)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.timeslot, other.timeslot)
                && java.util.Objects.equals(this.packageTypes, other.packageTypes)
                && java.util.Objects.equals(this.nestedPackages, other.nestedPackages)
                && java.util.Objects.equals(this.packageCounts, other.packageCounts)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.reservedAt, other.reservedAt)
                && java.util.Objects.equals(this.expiresAt, other.expiresAt)
                && java.util.Objects.equals(this.replacedReservationId, other.replacedReservationId)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reservationId, this.marketLocationId, this.shipmentId,
                this.timeslot, this.packageTypes, this.nestedPackages, this.packageCounts, this.status,
                this.reservedAt, this.expiresAt, this.replacedReservationId, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentSlotReserveResponse[")
                .append("reservationId=").append(this.reservationId)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(", shipmentId=").append(this.shipmentId)
                .append(", timeslot=").append(this.timeslot)
                .append(", packageTypes=").append(this.packageTypes)
                .append(", nestedPackages=").append(this.nestedPackages)
                .append(", packageCounts=").append(this.packageCounts)
                .append(", status=").append(this.status)
                .append(", reservedAt=").append(this.reservedAt)
                .append(", expiresAt=").append(this.expiresAt)
                .append(", replacedReservationId=").append(this.replacedReservationId)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentSlotReserveResponse.shipmentId is required");
        }

        if (timeslot != null) {
            timeslot.validate();
        }

        if (packageCounts != null) {
            for (var item2 : packageCounts) {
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

        private String reservationId;
        private String marketLocationId;
        private String shipmentId;
        private ShipmentFboTimeslot timeslot;
        private List<ShipmentFboPackageType> packageTypes;
        private Boolean nestedPackages;
        private List<ShipmentFboPackageCount> packageCounts;
        private ShipmentSlotReserveResponseStatusValue status;
        private OffsetDateTime reservedAt;
        private OffsetDateTime expiresAt;
        private String replacedReservationId;
        private List<ShipmentSlotReserveFieldError> errors;

        public Builder reservationId(String value) {
            this.reservationId = value;
            return this;
        }

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder timeslot(ShipmentFboTimeslot value) {
            this.timeslot = value;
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

        public Builder status(ShipmentSlotReserveResponseStatusValue value) {
            this.status = value;
            return this;
        }

        public Builder reservedAt(OffsetDateTime value) {
            this.reservedAt = value;
            return this;
        }

        public Builder expiresAt(OffsetDateTime value) {
            this.expiresAt = value;
            return this;
        }

        public Builder replacedReservationId(String value) {
            this.replacedReservationId = value;
            return this;
        }

        public Builder errors(List<ShipmentSlotReserveFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentSlotReserveResponse build() {
            return new ShipmentSlotReserveResponse(reservationId, marketLocationId, shipmentId, timeslot,
                    packageTypes, nestedPackages, packageCounts, status, reservedAt, expiresAt,
                    replacedReservationId, errors);
        }
    }
}
