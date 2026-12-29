package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsWarehousePassCreateRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("vehicles")
    private final List<OrdersFbsWarehousePassVehicle> vehicles;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsWarehousePassCreateRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("vehicles") List<OrdersFbsWarehousePassVehicle> vehicles) {
        this.shipmentId = shipmentId;
        this.vehicles = vehicles;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public List<OrdersFbsWarehousePassVehicle> vehicles() {
        return this.vehicles;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsWarehousePassCreateRequest)) {
            return false;
        }
        OrdersFbsWarehousePassCreateRequest other = (OrdersFbsWarehousePassCreateRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.vehicles, other.vehicles);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.vehicles);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsWarehousePassCreateRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", vehicles=").append(this.vehicles)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("OrdersFbsWarehousePassCreateRequest.shipmentId is required");
        }

        if (vehicles == null) {
            throw new IllegalArgumentException("OrdersFbsWarehousePassCreateRequest.vehicles is required");
        }
        if (vehicles != null) {
            for (var item2 : vehicles) {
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
        private List<OrdersFbsWarehousePassVehicle> vehicles;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder vehicles(List<OrdersFbsWarehousePassVehicle> value) {
            this.vehicles = value;
            return this;
        }

        public OrdersFbsWarehousePassCreateRequest build() {
            return new OrdersFbsWarehousePassCreateRequest(shipmentId, vehicles);
        }
    }
}
