package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsCourierVehicle {

    @JsonProperty("model")
    private final String model;
    @JsonProperty("plate_number")
    private final String plateNumber;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsCourierVehicle(@JsonProperty("model") String model,
            @JsonProperty("plate_number") String plateNumber) {
        this.model = model;
        this.plateNumber = plateNumber;
    }

    public String model() {
        return this.model;
    }

    public String plateNumber() {
        return this.plateNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsCourierVehicle)) {
            return false;
        }
        OrdersFbsCourierVehicle other = (OrdersFbsCourierVehicle) obj;
        return java.util.Objects.equals(this.model, other.model)
                && java.util.Objects.equals(this.plateNumber, other.plateNumber);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.model, this.plateNumber);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsCourierVehicle[")
                .append("model=").append(this.model)
                .append(", plateNumber=").append(this.plateNumber)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String model;
        private String plateNumber;

        public Builder model(String value) {
            this.model = value;
            return this;
        }

        public Builder plateNumber(String value) {
            this.plateNumber = value;
            return this;
        }

        public OrdersFbsCourierVehicle build() {
            return new OrdersFbsCourierVehicle(model, plateNumber);
        }
    }
}
