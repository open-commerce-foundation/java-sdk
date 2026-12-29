package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsWarehousePassVehicleV2 {

    @JsonProperty("driver_name")
    private final String driverName;
    @JsonProperty("driver_phone")
    private final String driverPhone;
    @JsonProperty("vehicle_model")
    private final String vehicleModel;
    @JsonProperty("vehicle_plate")
    private final String vehiclePlate;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsWarehousePassVehicleV2(@JsonProperty("driver_name") String driverName,
            @JsonProperty("driver_phone") String driverPhone,
            @JsonProperty("vehicle_model") String vehicleModel,
            @JsonProperty("vehicle_plate") String vehiclePlate) {
        this.driverName = driverName;
        this.driverPhone = driverPhone;
        this.vehicleModel = vehicleModel;
        this.vehiclePlate = vehiclePlate;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsWarehousePassVehicleV2)) {
            return false;
        }
        OrdersFbsWarehousePassVehicleV2 other = (OrdersFbsWarehousePassVehicleV2) obj;
        return java.util.Objects.equals(this.driverName, other.driverName)
                && java.util.Objects.equals(this.driverPhone, other.driverPhone)
                && java.util.Objects.equals(this.vehicleModel, other.vehicleModel)
                && java.util.Objects.equals(this.vehiclePlate, other.vehiclePlate);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.driverName, this.driverPhone, this.vehicleModel,
                this.vehiclePlate);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsWarehousePassVehicleV2[")
                .append("driverName=").append(this.driverName)
                .append(", driverPhone=").append(this.driverPhone)
                .append(", vehicleModel=").append(this.vehicleModel)
                .append(", vehiclePlate=").append(this.vehiclePlate)
                .append(']').toString();
    }

    public void validate() {
        if (driverName == null) {
            throw new IllegalArgumentException("OrdersFbsWarehousePassVehicleV2.driverName is required");
        }

        if (driverPhone == null) {
            throw new IllegalArgumentException("OrdersFbsWarehousePassVehicleV2.driverPhone is required");
        }

        if (vehicleModel == null) {
            throw new IllegalArgumentException("OrdersFbsWarehousePassVehicleV2.vehicleModel is required");
        }

        if (vehiclePlate == null) {
            throw new IllegalArgumentException("OrdersFbsWarehousePassVehicleV2.vehiclePlate is required");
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

        public OrdersFbsWarehousePassVehicleV2 build() {
            return new OrdersFbsWarehousePassVehicleV2(driverName, driverPhone, vehicleModel, vehiclePlate);
        }
    }
}
