package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentPackageRemoveRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("package_ids")
    private final List<String> packageIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentPackageRemoveRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("package_ids") List<String> packageIds) {
        this.shipmentId = shipmentId;
        this.packageIds = packageIds;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public List<String> packageIds() {
        return this.packageIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentPackageRemoveRequest)) {
            return false;
        }
        OrdersFbsShipmentPackageRemoveRequest other = (OrdersFbsShipmentPackageRemoveRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.packageIds, other.packageIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.packageIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentPackageRemoveRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", packageIds=").append(this.packageIds)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsShipmentPackageRemoveRequest.shipmentId is required");
        }

        if (packageIds == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsShipmentPackageRemoveRequest.packageIds is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;
        private List<String> packageIds;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder packageIds(List<String> value) {
            this.packageIds = value;
            return this;
        }

        public OrdersFbsShipmentPackageRemoveRequest build() {
            return new OrdersFbsShipmentPackageRemoveRequest(shipmentId, packageIds);
        }
    }
}
