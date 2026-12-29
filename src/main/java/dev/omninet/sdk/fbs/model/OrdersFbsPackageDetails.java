package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsPackageDetails {

    @JsonProperty("package_id")
    private final String packageId;
    @JsonProperty("package_number")
    private final Integer packageNumber;
    @JsonProperty("type")
    private final OrdersFbsShipmentPackageType type;
    @JsonProperty("status")
    private final OrdersFbsShipmentPackageStatus status;
    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("parameters")
    private final OrdersFbsPackageParameters parameters;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;
    @JsonProperty("order_ids")
    private final List<String> orderIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsPackageDetails(@JsonProperty("package_id") String packageId,
            @JsonProperty("package_number") Integer packageNumber,
            @JsonProperty("type") OrdersFbsShipmentPackageType type,
            @JsonProperty("status") OrdersFbsShipmentPackageStatus status,
            @JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("parameters") OrdersFbsPackageParameters parameters,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt,
            @JsonProperty("order_ids") List<String> orderIds) {
        this.packageId = packageId;
        this.packageNumber = packageNumber;
        this.type = type;
        this.status = status;
        this.shipmentId = shipmentId;
        this.parameters = parameters;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.orderIds = orderIds;
    }

    public String packageId() {
        return this.packageId;
    }

    public Integer packageNumber() {
        return this.packageNumber;
    }

    public OrdersFbsShipmentPackageType type() {
        return this.type;
    }

    public OrdersFbsShipmentPackageStatus status() {
        return this.status;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public OrdersFbsPackageParameters parameters() {
        return this.parameters;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    public List<String> orderIds() {
        return this.orderIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsPackageDetails)) {
            return false;
        }
        OrdersFbsPackageDetails other = (OrdersFbsPackageDetails) obj;
        return java.util.Objects.equals(this.packageId, other.packageId)
                && java.util.Objects.equals(this.packageNumber, other.packageNumber)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.parameters, other.parameters)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.orderIds, other.orderIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packageId, this.packageNumber, this.type, this.status,
                this.shipmentId, this.parameters, this.createdAt, this.updatedAt, this.orderIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsPackageDetails[")
                .append("packageId=").append(this.packageId)
                .append(", packageNumber=").append(this.packageNumber)
                .append(", type=").append(this.type)
                .append(", status=").append(this.status)
                .append(", shipmentId=").append(this.shipmentId)
                .append(", parameters=").append(this.parameters)
                .append(", createdAt=").append(this.createdAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(", orderIds=").append(this.orderIds)
                .append(']').toString();
    }

    public void validate() {
        if (packageId == null) {
            throw new IllegalArgumentException("OrdersFbsPackageDetails.packageId is required");
        }

        if (type == null) {
            throw new IllegalArgumentException("OrdersFbsPackageDetails.type is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFbsPackageDetails.status is required");
        }

        if (parameters != null) {
            parameters.validate();
        }

        if (orderIds != null && orderIds.size() < 1) {
            throw new IllegalArgumentException("orderIds minItems 1");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String packageId;
        private Integer packageNumber;
        private OrdersFbsShipmentPackageType type;
        private OrdersFbsShipmentPackageStatus status;
        private String shipmentId;
        private OrdersFbsPackageParameters parameters;
        private OffsetDateTime createdAt;
        private OffsetDateTime updatedAt;
        private List<String> orderIds;

        public Builder packageId(String value) {
            this.packageId = value;
            return this;
        }

        public Builder packageNumber(Integer value) {
            this.packageNumber = value;
            return this;
        }

        public Builder type(OrdersFbsShipmentPackageType value) {
            this.type = value;
            return this;
        }

        public Builder status(OrdersFbsShipmentPackageStatus value) {
            this.status = value;
            return this;
        }

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder parameters(OrdersFbsPackageParameters value) {
            this.parameters = value;
            return this;
        }

        public Builder createdAt(OffsetDateTime value) {
            this.createdAt = value;
            return this;
        }

        public Builder updatedAt(OffsetDateTime value) {
            this.updatedAt = value;
            return this;
        }

        public Builder orderIds(List<String> value) {
            this.orderIds = value;
            return this;
        }

        public OrdersFbsPackageDetails build() {
            return new OrdersFbsPackageDetails(packageId, packageNumber, type, status, shipmentId, parameters,
                    createdAt, updatedAt, orderIds);
        }
    }
}
