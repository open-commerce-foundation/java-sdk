package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentCreateResponse {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("packages")
    private final List<OrdersFbsShipmentCreateResponsePackageItem> packages;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentCreateResponse(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("packages") List<OrdersFbsShipmentCreateResponsePackageItem> packages) {
        this.shipmentId = shipmentId;
        this.packages = packages;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public List<OrdersFbsShipmentCreateResponsePackageItem> packages() {
        return this.packages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentCreateResponse)) {
            return false;
        }
        OrdersFbsShipmentCreateResponse other = (OrdersFbsShipmentCreateResponse) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.packages, other.packages);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.packages);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentCreateResponse[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", packages=").append(this.packages)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentCreateResponse.shipmentId is required");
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
        private List<OrdersFbsShipmentCreateResponsePackageItem> packages;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder packages(List<OrdersFbsShipmentCreateResponsePackageItem> value) {
            this.packages = value;
            return this;
        }

        public OrdersFbsShipmentCreateResponse build() {
            return new OrdersFbsShipmentCreateResponse(shipmentId, packages);
        }
    }
}
