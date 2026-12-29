package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsWarehousePassVehicle {

    @JsonProperty("driver_full_name")
    private final String driverFullName;
    @JsonProperty("driver_phone")
    private final String driverPhone;
    @JsonProperty("vehicle_model")
    private final String vehicleModel;
    @JsonProperty("vehicle_plate_number")
    private final String vehiclePlateNumber;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsWarehousePassVehicle(@JsonProperty("driver_full_name") String driverFullName,
            @JsonProperty("driver_phone") String driverPhone,
            @JsonProperty("vehicle_model") String vehicleModel,
            @JsonProperty("vehicle_plate_number") String vehiclePlateNumber) {
        this.driverFullName = driverFullName;
        this.driverPhone = driverPhone;
        this.vehicleModel = vehicleModel;
        this.vehiclePlateNumber = vehiclePlateNumber;
    }

    public String driverFullName() {
        return this.driverFullName;
    }

    public String driverPhone() {
        return this.driverPhone;
    }

    public String vehicleModel() {
        return this.vehicleModel;
    }

    public String vehiclePlateNumber() {
        return this.vehiclePlateNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsWarehousePassVehicle)) {
            return false;
        }
        OrdersFbsWarehousePassVehicle other = (OrdersFbsWarehousePassVehicle) obj;
        return java.util.Objects.equals(this.driverFullName, other.driverFullName)
                && java.util.Objects.equals(this.driverPhone, other.driverPhone)
                && java.util.Objects.equals(this.vehicleModel, other.vehicleModel)
                && java.util.Objects.equals(this.vehiclePlateNumber, other.vehiclePlateNumber);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.driverFullName, this.driverPhone, this.vehicleModel,
                this.vehiclePlateNumber);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsWarehousePassVehicle[")
                .append("driverFullName=").append(this.driverFullName)
                .append(", driverPhone=").append(this.driverPhone)
                .append(", vehicleModel=").append(this.vehicleModel)
                .append(", vehiclePlateNumber=").append(this.vehiclePlateNumber)
                .append(']').toString();
    }

    public void validate() {
        if (driverFullName == null) {
            throw new IllegalArgumentException("OrdersFbsWarehousePassVehicle.driverFullName is required");
        }

        if (driverPhone == null) {
            throw new IllegalArgumentException("OrdersFbsWarehousePassVehicle.driverPhone is required");
        }

        if (vehicleModel == null) {
            throw new IllegalArgumentException("OrdersFbsWarehousePassVehicle.vehicleModel is required");
        }

        if (vehiclePlateNumber == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsWarehousePassVehicle.vehiclePlateNumber is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String driverFullName;
        private String driverPhone;
        private String vehicleModel;
        private String vehiclePlateNumber;

        public Builder driverFullName(String value) {
            this.driverFullName = value;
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

        public Builder vehiclePlateNumber(String value) {
            this.vehiclePlateNumber = value;
            return this;
        }

        public OrdersFbsWarehousePassVehicle build() {
            return new OrdersFbsWarehousePassVehicle(driverFullName, driverPhone, vehicleModel,
                    vehiclePlateNumber);
        }
    }
}
