package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentUpdateResponsePackageItem {

    @JsonProperty("package_id")
    private final String packageId;
    @JsonProperty("package_number")
    private final Integer packageNumber;
    @JsonProperty("type")
    private final OrdersFbsShipmentPackageType type;
    @JsonProperty("merchant_order_ids")
    private final List<String> merchantOrderIds;
    @JsonProperty("parameters")
    private final OrdersFbsPackageParameters parameters;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentUpdateResponsePackageItem(@JsonProperty("package_id") String packageId,
            @JsonProperty("package_number") Integer packageNumber,
            @JsonProperty("type") OrdersFbsShipmentPackageType type,
            @JsonProperty("merchant_order_ids") List<String> merchantOrderIds,
            @JsonProperty("parameters") OrdersFbsPackageParameters parameters) {
        this.packageId = packageId;
        this.packageNumber = packageNumber;
        this.type = type;
        this.merchantOrderIds = merchantOrderIds;
        this.parameters = parameters;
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

    public List<String> merchantOrderIds() {
        return this.merchantOrderIds;
    }

    public OrdersFbsPackageParameters parameters() {
        return this.parameters;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentUpdateResponsePackageItem)) {
            return false;
        }
        OrdersFbsShipmentUpdateResponsePackageItem other = (OrdersFbsShipmentUpdateResponsePackageItem) obj;
        return java.util.Objects.equals(this.packageId, other.packageId)
                && java.util.Objects.equals(this.packageNumber, other.packageNumber)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.merchantOrderIds, other.merchantOrderIds)
                && java.util.Objects.equals(this.parameters, other.parameters);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packageId, this.packageNumber, this.type, this.merchantOrderIds,
                this.parameters);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentUpdateResponsePackageItem[")
                .append("packageId=").append(this.packageId)
                .append(", packageNumber=").append(this.packageNumber)
                .append(", type=").append(this.type)
                .append(", merchantOrderIds=").append(this.merchantOrderIds)
                .append(", parameters=").append(this.parameters)
                .append(']').toString();
    }

    public void validate() {
        if (packageId == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsShipmentUpdateResponsePackageItem.packageId is required");
        }

        if (packageNumber == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsShipmentUpdateResponsePackageItem.packageNumber is required");
        }

        if (type == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentUpdateResponsePackageItem.type is required");
        }

        if (merchantOrderIds == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsShipmentUpdateResponsePackageItem.merchantOrderIds is required");
        }

        if (parameters != null) {
            parameters.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String packageId;
        private Integer packageNumber;
        private OrdersFbsShipmentPackageType type;
        private List<String> merchantOrderIds;
        private OrdersFbsPackageParameters parameters;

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

        public Builder merchantOrderIds(List<String> value) {
            this.merchantOrderIds = value;
            return this;
        }

        public Builder parameters(OrdersFbsPackageParameters value) {
            this.parameters = value;
            return this;
        }

        public OrdersFbsShipmentUpdateResponsePackageItem build() {
            return new OrdersFbsShipmentUpdateResponsePackageItem(packageId, packageNumber, type,
                    merchantOrderIds, parameters);
        }
    }
}
