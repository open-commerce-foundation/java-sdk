package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboListItem {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("shipment_date")
    private final String shipmentDate;
    @JsonProperty("status")
    private final ShipmentFboStatus status;
    @JsonProperty("timeslot")
    private final ShipmentFboTimeslot timeslot;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "reservation_expires_at")
    private final OffsetDateTime reservationExpiresAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboListItem(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("shipment_date") String shipmentDate,
            @JsonProperty("status") ShipmentFboStatus status,
            @JsonProperty("timeslot") ShipmentFboTimeslot timeslot,
            @JsonProperty("reservation_expires_at") OffsetDateTime reservationExpiresAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt) {
        this.shipmentId = shipmentId;
        this.marketLocationId = marketLocationId;
        this.shipmentDate = shipmentDate;
        this.status = status;
        this.timeslot = timeslot;
        this.reservationExpiresAt = reservationExpiresAt;
        this.updatedAt = updatedAt;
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

    public ShipmentFboTimeslot timeslot() {
        return this.timeslot;
    }

    public OffsetDateTime reservationExpiresAt() {
        return this.reservationExpiresAt;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboListItem)) {
            return false;
        }
        ShipmentFboListItem other = (ShipmentFboListItem) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.shipmentDate, other.shipmentDate)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.timeslot, other.timeslot)
                && java.util.Objects.equals(this.reservationExpiresAt, other.reservationExpiresAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.marketLocationId, this.shipmentDate, this.status,
                this.timeslot, this.reservationExpiresAt, this.updatedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboListItem[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(", shipmentDate=").append(this.shipmentDate)
                .append(", status=").append(this.status)
                .append(", timeslot=").append(this.timeslot)
                .append(", reservationExpiresAt=").append(this.reservationExpiresAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentFboListItem.shipmentId is required");
        }

        if (marketLocationId == null) {
            throw new IllegalArgumentException("ShipmentFboListItem.marketLocationId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("ShipmentFboListItem.status is required");
        }

        if (timeslot != null) {
            timeslot.validate();
        }

        if (updatedAt == null) {
            throw new IllegalArgumentException("ShipmentFboListItem.updatedAt is required");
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
        private ShipmentFboTimeslot timeslot;
        private OffsetDateTime reservationExpiresAt;
        private OffsetDateTime updatedAt;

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

        public Builder timeslot(ShipmentFboTimeslot value) {
            this.timeslot = value;
            return this;
        }

        public Builder reservationExpiresAt(OffsetDateTime value) {
            this.reservationExpiresAt = value;
            return this;
        }

        public Builder updatedAt(OffsetDateTime value) {
            this.updatedAt = value;
            return this;
        }

        public ShipmentFboListItem build() {
            return new ShipmentFboListItem(shipmentId, marketLocationId, shipmentDate, status, timeslot,
                    reservationExpiresAt, updatedAt);
        }
    }
}
