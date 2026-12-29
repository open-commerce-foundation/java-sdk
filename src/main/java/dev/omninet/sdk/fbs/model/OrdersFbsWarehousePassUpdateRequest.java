package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsWarehousePassUpdateRequest {

    @JsonProperty("shipment_ids")
    private final List<String> shipmentIds;
    @JsonProperty("vehicle")
    private final OrdersFbsWarehousePassVehicleV2 vehicle;
    @JsonProperty("idempotency_key")
    private final String idempotencyKey;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsWarehousePassUpdateRequest(@JsonProperty("shipment_ids") List<String> shipmentIds,
            @JsonProperty("vehicle") OrdersFbsWarehousePassVehicleV2 vehicle,
            @JsonProperty("idempotency_key") String idempotencyKey) {
        this.shipmentIds = shipmentIds;
        this.vehicle = vehicle;
        this.idempotencyKey = idempotencyKey;
    }

    public List<String> shipmentIds() {
        return this.shipmentIds;
    }

    public OrdersFbsWarehousePassVehicleV2 vehicle() {
        return this.vehicle;
    }

    public String idempotencyKey() {
        return this.idempotencyKey;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsWarehousePassUpdateRequest)) {
            return false;
        }
        OrdersFbsWarehousePassUpdateRequest other = (OrdersFbsWarehousePassUpdateRequest) obj;
        return java.util.Objects.equals(this.shipmentIds, other.shipmentIds)
                && java.util.Objects.equals(this.vehicle, other.vehicle)
                && java.util.Objects.equals(this.idempotencyKey, other.idempotencyKey);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentIds, this.vehicle, this.idempotencyKey);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsWarehousePassUpdateRequest[")
                .append("shipmentIds=").append(this.shipmentIds)
                .append(", vehicle=").append(this.vehicle)
                .append(", idempotencyKey=").append(this.idempotencyKey)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentIds == null) {
            throw new IllegalArgumentException("OrdersFbsWarehousePassUpdateRequest.shipmentIds is required");
        }

        if (vehicle == null) {
            throw new IllegalArgumentException("OrdersFbsWarehousePassUpdateRequest.vehicle is required");
        }
        if (vehicle != null) {
            vehicle.validate();
        }

        if (idempotencyKey == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsWarehousePassUpdateRequest.idempotencyKey is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> shipmentIds;
        private OrdersFbsWarehousePassVehicleV2 vehicle;
        private String idempotencyKey;

        public Builder shipmentIds(List<String> value) {
            this.shipmentIds = value;
            return this;
        }

        public Builder vehicle(OrdersFbsWarehousePassVehicleV2 value) {
            this.vehicle = value;
            return this;
        }

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public OrdersFbsWarehousePassUpdateRequest build() {
            return new OrdersFbsWarehousePassUpdateRequest(shipmentIds, vehicle, idempotencyKey);
        }
    }
}
