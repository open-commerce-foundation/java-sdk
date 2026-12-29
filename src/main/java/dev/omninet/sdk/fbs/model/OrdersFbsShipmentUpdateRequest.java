package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentUpdateRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("shipment_date")
    private final String shipmentDate;
    @JsonProperty("packages")
    private final List<OrdersFbsShipmentPackageItem> packages;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentUpdateRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("shipment_date") String shipmentDate,
            @JsonProperty("packages") List<OrdersFbsShipmentPackageItem> packages) {
        this.shipmentId = shipmentId;
        this.shipmentDate = shipmentDate;
        this.packages = packages;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public String shipmentDate() {
        return this.shipmentDate;
    }

    public List<OrdersFbsShipmentPackageItem> packages() {
        return this.packages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentUpdateRequest)) {
            return false;
        }
        OrdersFbsShipmentUpdateRequest other = (OrdersFbsShipmentUpdateRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.shipmentDate, other.shipmentDate)
                && java.util.Objects.equals(this.packages, other.packages);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.shipmentDate, this.packages);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentUpdateRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", shipmentDate=").append(this.shipmentDate)
                .append(", packages=").append(this.packages)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentUpdateRequest.shipmentId is required");
        }

        if (packages == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentUpdateRequest.packages is required");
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
        private String shipmentDate;
        private List<OrdersFbsShipmentPackageItem> packages;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder shipmentDate(String value) {
            this.shipmentDate = value;
            return this;
        }

        public Builder packages(List<OrdersFbsShipmentPackageItem> value) {
            this.packages = value;
            return this;
        }

        public OrdersFbsShipmentUpdateRequest build() {
            return new OrdersFbsShipmentUpdateRequest(shipmentId, shipmentDate, packages);
        }
    }
}
