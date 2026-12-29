package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentPackageAddRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("packages")
    private final List<OrdersFbsShipmentPackageAddInputItem> packages;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentPackageAddRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("packages") List<OrdersFbsShipmentPackageAddInputItem> packages) {
        this.shipmentId = shipmentId;
        this.packages = packages;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public List<OrdersFbsShipmentPackageAddInputItem> packages() {
        return this.packages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentPackageAddRequest)) {
            return false;
        }
        OrdersFbsShipmentPackageAddRequest other = (OrdersFbsShipmentPackageAddRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.packages, other.packages);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.packages);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentPackageAddRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", packages=").append(this.packages)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageAddRequest.shipmentId is required");
        }

        if (packages == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageAddRequest.packages is required");
        }
        if (packages != null) {
            for (var item2 : packages) {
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
        private List<OrdersFbsShipmentPackageAddInputItem> packages;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder packages(List<OrdersFbsShipmentPackageAddInputItem> value) {
            this.packages = value;
            return this;
        }

        public OrdersFbsShipmentPackageAddRequest build() {
            return new OrdersFbsShipmentPackageAddRequest(shipmentId, packages);
        }
    }
}
