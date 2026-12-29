package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsPackageListFilter {

    @JsonProperty("package_ids")
    private final List<String> packageIds;
    @JsonProperty("shipment_id")
    private final List<String> shipmentId;
    @JsonProperty("is_attached")
    private final Boolean isAttached;
    @JsonProperty("type")
    private final List<OrdersFbsShipmentPackageType> type;
    @JsonProperty("status")
    private final List<OrdersFbsShipmentPackageStatus> status;
    @JsonProperty("order_ids")
    private final List<String> orderIds;
    @JsonProperty("client_order_ids")
    private final List<String> clientOrderIds;
    @JsonProperty("location_id")
    private final List<String> locationId;
    @JsonProperty("market_location_id")
    private final List<String> marketLocationId;
    @JsonProperty("created_at_from")
    private final OffsetDateTime createdAtFrom;
    @JsonProperty("created_at_to")
    private final OffsetDateTime createdAtTo;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsPackageListFilter(@JsonProperty("package_ids") List<String> packageIds,
            @JsonProperty("shipment_id") List<String> shipmentId,
            @JsonProperty("is_attached") Boolean isAttached,
            @JsonProperty("type") List<OrdersFbsShipmentPackageType> type,
            @JsonProperty("status") List<OrdersFbsShipmentPackageStatus> status,
            @JsonProperty("order_ids") List<String> orderIds,
            @JsonProperty("client_order_ids") List<String> clientOrderIds,
            @JsonProperty("location_id") List<String> locationId,
            @JsonProperty("market_location_id") List<String> marketLocationId,
            @JsonProperty("created_at_from") OffsetDateTime createdAtFrom,
            @JsonProperty("created_at_to") OffsetDateTime createdAtTo) {
        this.packageIds = packageIds;
        this.shipmentId = shipmentId;
        this.isAttached = isAttached;
        this.type = type;
        this.status = status;
        this.orderIds = orderIds;
        this.clientOrderIds = clientOrderIds;
        this.locationId = locationId;
        this.marketLocationId = marketLocationId;
        this.createdAtFrom = createdAtFrom;
        this.createdAtTo = createdAtTo;
    }

    public List<String> packageIds() {
        return this.packageIds;
    }

    public List<String> shipmentId() {
        return this.shipmentId;
    }

    public Boolean isAttached() {
        return this.isAttached;
    }

    public List<OrdersFbsShipmentPackageType> type() {
        return this.type;
    }

    public List<OrdersFbsShipmentPackageStatus> status() {
        return this.status;
    }

    public List<String> orderIds() {
        return this.orderIds;
    }

    public List<String> clientOrderIds() {
        return this.clientOrderIds;
    }

    public List<String> locationId() {
        return this.locationId;
    }

    public List<String> marketLocationId() {
        return this.marketLocationId;
    }

    public OffsetDateTime createdAtFrom() {
        return this.createdAtFrom;
    }

    public OffsetDateTime createdAtTo() {
        return this.createdAtTo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsPackageListFilter)) {
            return false;
        }
        OrdersFbsPackageListFilter other = (OrdersFbsPackageListFilter) obj;
        return java.util.Objects.equals(this.packageIds, other.packageIds)
                && java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.isAttached, other.isAttached)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.orderIds, other.orderIds)
                && java.util.Objects.equals(this.clientOrderIds, other.clientOrderIds)
                && java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.createdAtFrom, other.createdAtFrom)
                && java.util.Objects.equals(this.createdAtTo, other.createdAtTo);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packageIds, this.shipmentId, this.isAttached, this.type,
                this.status, this.orderIds, this.clientOrderIds, this.locationId, this.marketLocationId,
                this.createdAtFrom, this.createdAtTo);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsPackageListFilter[")
                .append("packageIds=").append(this.packageIds)
                .append(", shipmentId=").append(this.shipmentId)
                .append(", isAttached=").append(this.isAttached)
                .append(", type=").append(this.type)
                .append(", status=").append(this.status)
                .append(", orderIds=").append(this.orderIds)
                .append(", clientOrderIds=").append(this.clientOrderIds)
                .append(", locationId=").append(this.locationId)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(", createdAtFrom=").append(this.createdAtFrom)
                .append(", createdAtTo=").append(this.createdAtTo)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> packageIds;
        private List<String> shipmentId;
        private Boolean isAttached;
        private List<OrdersFbsShipmentPackageType> type;
        private List<OrdersFbsShipmentPackageStatus> status;
        private List<String> orderIds;
        private List<String> clientOrderIds;
        private List<String> locationId;
        private List<String> marketLocationId;
        private OffsetDateTime createdAtFrom;
        private OffsetDateTime createdAtTo;

        public Builder packageIds(List<String> value) {
            this.packageIds = value;
            return this;
        }

        public Builder shipmentId(List<String> value) {
            this.shipmentId = value;
            return this;
        }

        public Builder isAttached(Boolean value) {
            this.isAttached = value;
            return this;
        }

        public Builder type(List<OrdersFbsShipmentPackageType> value) {
            this.type = value;
            return this;
        }

        public Builder status(List<OrdersFbsShipmentPackageStatus> value) {
            this.status = value;
            return this;
        }

        public Builder orderIds(List<String> value) {
            this.orderIds = value;
            return this;
        }

        public Builder clientOrderIds(List<String> value) {
            this.clientOrderIds = value;
            return this;
        }

        public Builder locationId(List<String> value) {
            this.locationId = value;
            return this;
        }

        public Builder marketLocationId(List<String> value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder createdAtFrom(OffsetDateTime value) {
            this.createdAtFrom = value;
            return this;
        }

        public Builder createdAtTo(OffsetDateTime value) {
            this.createdAtTo = value;
            return this;
        }

        public OrdersFbsPackageListFilter build() {
            return new OrdersFbsPackageListFilter(packageIds, shipmentId, isAttached, type, status, orderIds,
                    clientOrderIds, locationId, marketLocationId, createdAtFrom, createdAtTo);
        }
    }
}
