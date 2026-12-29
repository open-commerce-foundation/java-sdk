package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentGetResponse {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("shipment_date")
    private final String shipmentDate;
    @JsonProperty("status")
    private final OrdersFbsShipmentStatus status;
    @JsonProperty("created_at")
    private final String createdAt;
    @JsonProperty("updated_at")
    private final String updatedAt;
    @JsonProperty("planned_qty_packages")
    private final Integer plannedQtyPackages;
    @JsonProperty("accepted_qty_packages")
    private final Integer acceptedQtyPackages;
    @JsonProperty("packages")
    private final List<OrdersFbsShipmentPackageResponseItem> packages;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentGetResponse(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("shipment_date") String shipmentDate,
            @JsonProperty("status") OrdersFbsShipmentStatus status,
            @JsonProperty("created_at") String createdAt,
            @JsonProperty("updated_at") String updatedAt,
            @JsonProperty("planned_qty_packages") Integer plannedQtyPackages,
            @JsonProperty("accepted_qty_packages") Integer acceptedQtyPackages,
            @JsonProperty("packages") List<OrdersFbsShipmentPackageResponseItem> packages) {
        this.shipmentId = shipmentId;
        this.marketLocationId = marketLocationId;
        this.shipmentDate = shipmentDate;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.plannedQtyPackages = plannedQtyPackages;
        this.acceptedQtyPackages = acceptedQtyPackages;
        this.packages = packages;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public String shipmentDate() {
        return this.shipmentDate;
    }

    public OrdersFbsShipmentStatus status() {
        return this.status;
    }

    public String createdAt() {
        return this.createdAt;
    }

    public String updatedAt() {
        return this.updatedAt;
    }

    public Integer plannedQtyPackages() {
        return this.plannedQtyPackages;
    }

    public Integer acceptedQtyPackages() {
        return this.acceptedQtyPackages;
    }

    public List<OrdersFbsShipmentPackageResponseItem> packages() {
        return this.packages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentGetResponse)) {
            return false;
        }
        OrdersFbsShipmentGetResponse other = (OrdersFbsShipmentGetResponse) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.shipmentDate, other.shipmentDate)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.plannedQtyPackages, other.plannedQtyPackages)
                && java.util.Objects.equals(this.acceptedQtyPackages, other.acceptedQtyPackages)
                && java.util.Objects.equals(this.packages, other.packages);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.marketLocationId, this.shipmentDate, this.status,
                this.createdAt, this.updatedAt, this.plannedQtyPackages, this.acceptedQtyPackages,
                this.packages);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentGetResponse[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(", shipmentDate=").append(this.shipmentDate)
                .append(", status=").append(this.status)
                .append(", createdAt=").append(this.createdAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(", plannedQtyPackages=").append(this.plannedQtyPackages)
                .append(", acceptedQtyPackages=").append(this.acceptedQtyPackages)
                .append(", packages=").append(this.packages)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentGetResponse.shipmentId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentGetResponse.status is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentGetResponse.createdAt is required");
        }

        if (updatedAt == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentGetResponse.updatedAt is required");
        }

        if (plannedQtyPackages == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentGetResponse.plannedQtyPackages is required");
        }

        if (acceptedQtyPackages == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsShipmentGetResponse.acceptedQtyPackages is required");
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
        private String marketLocationId;
        private String shipmentDate;
        private OrdersFbsShipmentStatus status;
        private String createdAt;
        private String updatedAt;
        private Integer plannedQtyPackages;
        private Integer acceptedQtyPackages;
        private List<OrdersFbsShipmentPackageResponseItem> packages;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder shipmentDate(String value) {
            this.shipmentDate = value;
            return this;
        }

        public Builder status(OrdersFbsShipmentStatus value) {
            this.status = value;
            return this;
        }

        public Builder createdAt(String value) {
            this.createdAt = value;
            return this;
        }

        public Builder updatedAt(String value) {
            this.updatedAt = value;
            return this;
        }

        public Builder plannedQtyPackages(Integer value) {
            this.plannedQtyPackages = value;
            return this;
        }

        public Builder acceptedQtyPackages(Integer value) {
            this.acceptedQtyPackages = value;
            return this;
        }

        public Builder packages(List<OrdersFbsShipmentPackageResponseItem> value) {
            this.packages = value;
            return this;
        }

        public OrdersFbsShipmentGetResponse build() {
            return new OrdersFbsShipmentGetResponse(shipmentId, marketLocationId, shipmentDate, status,
                    createdAt, updatedAt, plannedQtyPackages, acceptedQtyPackages, packages);
        }
    }
}
