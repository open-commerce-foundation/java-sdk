package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentPackageLabelsGetRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("package_ids")
    private final List<String> packageIds;
    @JsonProperty("format")
    private final OrdersFbsShipmentLabelFormat format;
    @JsonProperty("size")
    private final OrdersFbsShipmentLabelSize size;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentPackageLabelsGetRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("package_ids") List<String> packageIds,
            @JsonProperty("format") OrdersFbsShipmentLabelFormat format,
            @JsonProperty("size") OrdersFbsShipmentLabelSize size) {
        this.shipmentId = shipmentId;
        this.packageIds = packageIds;
        this.format = format;
        this.size = size;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public List<String> packageIds() {
        return this.packageIds;
    }

    public OrdersFbsShipmentLabelFormat format() {
        return this.format;
    }

    public OrdersFbsShipmentLabelSize size() {
        return this.size;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentPackageLabelsGetRequest)) {
            return false;
        }
        OrdersFbsShipmentPackageLabelsGetRequest other = (OrdersFbsShipmentPackageLabelsGetRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.packageIds, other.packageIds)
                && java.util.Objects.equals(this.format, other.format)
                && java.util.Objects.equals(this.size, other.size);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.packageIds, this.format, this.size);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentPackageLabelsGetRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", packageIds=").append(this.packageIds)
                .append(", format=").append(this.format)
                .append(", size=").append(this.size)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsShipmentPackageLabelsGetRequest.shipmentId is required");
        }

        if (format == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageLabelsGetRequest.format is required");
        }

        if (size == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageLabelsGetRequest.size is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;
        private List<String> packageIds;
        private OrdersFbsShipmentLabelFormat format;
        private OrdersFbsShipmentLabelSize size;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder packageIds(List<String> value) {
            this.packageIds = value;
            return this;
        }

        public Builder format(OrdersFbsShipmentLabelFormat value) {
            this.format = value;
            return this;
        }

        public Builder size(OrdersFbsShipmentLabelSize value) {
            this.size = value;
            return this;
        }

        public OrdersFbsShipmentPackageLabelsGetRequest build() {
            return new OrdersFbsShipmentPackageLabelsGetRequest(shipmentId, packageIds, format, size);
        }
    }
}
