package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboPass {

    @JsonProperty("driver_name")
    private final String driverName;
    @JsonProperty("driver_phone")
    private final String driverPhone;
    @JsonProperty("vehicle_model")
    private final String vehicleModel;
    @JsonProperty("vehicle_plate")
    private final String vehiclePlate;
    @JsonProperty("trailer_plate")
    private final String trailerPlate;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboPass(@JsonProperty("driver_name") String driverName,
            @JsonProperty("driver_phone") String driverPhone,
            @JsonProperty("vehicle_model") String vehicleModel,
            @JsonProperty("vehicle_plate") String vehiclePlate,
            @JsonProperty("trailer_plate") String trailerPlate) {
        this.driverName = driverName;
        this.driverPhone = driverPhone;
        this.vehicleModel = vehicleModel;
        this.vehiclePlate = vehiclePlate;
        this.trailerPlate = trailerPlate;
    }

    public String driverName() {
        return this.driverName;
    }

    public String driverPhone() {
        return this.driverPhone;
    }

    public String vehicleModel() {
        return this.vehicleModel;
    }

    public String vehiclePlate() {
        return this.vehiclePlate;
    }

    public String trailerPlate() {
        return this.trailerPlate;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboPass)) {
            return false;
        }
        ShipmentFboPass other = (ShipmentFboPass) obj;
        return java.util.Objects.equals(this.driverName, other.driverName)
                && java.util.Objects.equals(this.driverPhone, other.driverPhone)
                && java.util.Objects.equals(this.vehicleModel, other.vehicleModel)
                && java.util.Objects.equals(this.vehiclePlate, other.vehiclePlate)
                && java.util.Objects.equals(this.trailerPlate, other.trailerPlate);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.driverName, this.driverPhone, this.vehicleModel, this.vehiclePlate,
                this.trailerPlate);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboPass[")
                .append("driverName=").append(this.driverName)
                .append(", driverPhone=").append(this.driverPhone)
                .append(", vehicleModel=").append(this.vehicleModel)
                .append(", vehiclePlate=").append(this.vehiclePlate)
                .append(", trailerPlate=").append(this.trailerPlate)
                .append(']').toString();
    }

    public void validate() {
        if (driverName == null) {
            throw new IllegalArgumentException("ShipmentFboPass.driverName is required");
        }

        if (driverPhone == null) {
            throw new IllegalArgumentException("ShipmentFboPass.driverPhone is required");
        }

        if (vehicleModel == null) {
            throw new IllegalArgumentException("ShipmentFboPass.vehicleModel is required");
        }

        if (vehiclePlate == null) {
            throw new IllegalArgumentException("ShipmentFboPass.vehiclePlate is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String driverName;
        private String driverPhone;
        private String vehicleModel;
        private String vehiclePlate;
        private String trailerPlate;

        public Builder driverName(String value) {
            this.driverName = value;
            return this;
        }

        public Builder driverPhone(String value) {
            this.driverPhone = value;
            return this;
        }

        public Builder vehicleModel(String value) {
            this.vehicleModel = value;
            return this;
        }

        public Builder vehiclePlate(String value) {
            this.vehiclePlate = value;
            return this;
        }

        public Builder trailerPlate(String value) {
            this.trailerPlate = value;
            return this;
        }

        public ShipmentFboPass build() {
            return new ShipmentFboPass(driverName, driverPhone, vehicleModel, vehiclePlate, trailerPlate);
        }
    }
}
