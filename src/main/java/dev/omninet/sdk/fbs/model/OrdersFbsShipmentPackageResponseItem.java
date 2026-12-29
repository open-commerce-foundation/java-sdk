package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentPackageResponseItem {

    @JsonProperty("package_id")
    private final String packageId;
    @JsonProperty("package_number")
    private final Integer packageNumber;
    @JsonProperty("type")
    private final OrdersFbsShipmentPackageType type;
    @JsonProperty("status")
    private final OrdersFbsShipmentPackageStatus status;
    @JsonProperty("merchant_order_ids")
    private final List<String> merchantOrderIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentPackageResponseItem(@JsonProperty("package_id") String packageId,
            @JsonProperty("package_number") Integer packageNumber,
            @JsonProperty("type") OrdersFbsShipmentPackageType type,
            @JsonProperty("status") OrdersFbsShipmentPackageStatus status,
            @JsonProperty("merchant_order_ids") List<String> merchantOrderIds) {
        this.packageId = packageId;
        this.packageNumber = packageNumber;
        this.type = type;
        this.status = status;
        this.merchantOrderIds = merchantOrderIds;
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

    public List<String> merchantOrderIds() {
        return this.merchantOrderIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentPackageResponseItem)) {
            return false;
        }
        OrdersFbsShipmentPackageResponseItem other = (OrdersFbsShipmentPackageResponseItem) obj;
        return java.util.Objects.equals(this.packageId, other.packageId)
                && java.util.Objects.equals(this.packageNumber, other.packageNumber)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.merchantOrderIds, other.merchantOrderIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packageId, this.packageNumber, this.type, this.status,
                this.merchantOrderIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentPackageResponseItem[")
                .append("packageId=").append(this.packageId)
                .append(", packageNumber=").append(this.packageNumber)
                .append(", type=").append(this.type)
                .append(", status=").append(this.status)
                .append(", merchantOrderIds=").append(this.merchantOrderIds)
                .append(']').toString();
    }

    public void validate() {
        if (packageId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageResponseItem.packageId is required");
        }

        if (type == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageResponseItem.type is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageResponseItem.status is required");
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
        private List<String> merchantOrderIds;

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

        public Builder merchantOrderIds(List<String> value) {
            this.merchantOrderIds = value;
            return this;
        }

        public OrdersFbsShipmentPackageResponseItem build() {
            return new OrdersFbsShipmentPackageResponseItem(packageId, packageNumber, type, status,
                    merchantOrderIds);
        }
    }
}
