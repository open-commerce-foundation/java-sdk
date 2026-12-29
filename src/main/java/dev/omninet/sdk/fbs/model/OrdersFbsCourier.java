package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsCourier {

    @JsonProperty("name")
    private final String name;
    @JsonProperty("phone")
    private final String phone;
    @JsonProperty("vehicle")
    private final OrdersFbsCourierVehicle vehicle;
    @JsonProperty("estimated_arrival_at")
    private final OffsetDateTime estimatedArrivalAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsCourier(@JsonProperty("name") String name,
            @JsonProperty("phone") String phone,
            @JsonProperty("vehicle") OrdersFbsCourierVehicle vehicle,
            @JsonProperty("estimated_arrival_at") OffsetDateTime estimatedArrivalAt) {
        this.name = name;
        this.phone = phone;
        this.vehicle = vehicle;
        this.estimatedArrivalAt = estimatedArrivalAt;
    }

    public String name() {
        return this.name;
    }

    public String phone() {
        return this.phone;
    }

    public OrdersFbsCourierVehicle vehicle() {
        return this.vehicle;
    }

    public OffsetDateTime estimatedArrivalAt() {
        return this.estimatedArrivalAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsCourier)) {
            return false;
        }
        OrdersFbsCourier other = (OrdersFbsCourier) obj;
        return java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.phone, other.phone)
                && java.util.Objects.equals(this.vehicle, other.vehicle)
                && java.util.Objects.equals(this.estimatedArrivalAt, other.estimatedArrivalAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.name, this.phone, this.vehicle, this.estimatedArrivalAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsCourier[")
                .append("name=").append(this.name)
                .append(", phone=").append(this.phone)
                .append(", vehicle=").append(this.vehicle)
                .append(", estimatedArrivalAt=").append(this.estimatedArrivalAt)
                .append(']').toString();
    }

    public void validate() {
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
        private OrdersFbsCourierVehicle vehicle;
        private OffsetDateTime estimatedArrivalAt;

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder phone(String value) {
            this.phone = value;
            return this;
        }

        public Builder vehicle(OrdersFbsCourierVehicle value) {
            this.vehicle = value;
            return this;
        }

        public Builder estimatedArrivalAt(OffsetDateTime value) {
            this.estimatedArrivalAt = value;
            return this;
        }

        public OrdersFbsCourier build() {
            return new OrdersFbsCourier(name, phone, vehicle, estimatedArrivalAt);
        }
    }
}
