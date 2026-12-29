package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DbsTrackingCourier {

    @JsonProperty("name")
    private final String name;
    @JsonProperty("phone")
    private final String phone;
    @JsonProperty("vehicle")
    private final DbsTrackingVehicle vehicle;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DbsTrackingCourier(@JsonProperty("name") String name,
            @JsonProperty("phone") String phone,
            @JsonProperty("vehicle") DbsTrackingVehicle vehicle) {
        this.name = name;
        this.phone = phone;
        this.vehicle = vehicle;
    }

    public String name() {
        return this.name;
    }

    public String phone() {
        return this.phone;
    }

    public DbsTrackingVehicle vehicle() {
        return this.vehicle;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DbsTrackingCourier)) {
            return false;
        }
        DbsTrackingCourier other = (DbsTrackingCourier) obj;
        return java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.phone, other.phone)
                && java.util.Objects.equals(this.vehicle, other.vehicle);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.name, this.phone, this.vehicle);
    }

    @Override
    public String toString() {
        return new StringBuilder("DbsTrackingCourier[")
                .append("name=").append(this.name)
                .append(", phone=").append(this.phone)
                .append(", vehicle=").append(this.vehicle)
                .append(']').toString();
    }

    public void validate() {
        if (name == null) {
            throw new IllegalArgumentException("DbsTrackingCourier.name is required");
        }

        if (phone == null) {
            throw new IllegalArgumentException("DbsTrackingCourier.phone is required");
        }

        if (vehicle != null) {
            vehicle.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String name;
        private String phone;
        private DbsTrackingVehicle vehicle;

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder phone(String value) {
            this.phone = value;
            return this;
        }

        public Builder vehicle(DbsTrackingVehicle value) {
            this.vehicle = value;
            return this;
        }

        public DbsTrackingCourier build() {
            return new DbsTrackingCourier(name, phone, vehicle);
        }
    }
}
