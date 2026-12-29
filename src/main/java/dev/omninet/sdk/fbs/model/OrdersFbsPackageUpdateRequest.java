package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsPackageUpdateRequest {

    @JsonProperty("package_id")
    private final String packageId;
    @JsonProperty("type")
    private final OrdersFbsShipmentPackageType type;
    @JsonProperty("order_ids")
    private final List<String> orderIds;
    @JsonProperty("parameters")
    private final OrdersFbsPackageParameters parameters;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsPackageUpdateRequest(@JsonProperty("package_id") String packageId,
            @JsonProperty("type") OrdersFbsShipmentPackageType type,
            @JsonProperty("order_ids") List<String> orderIds,
            @JsonProperty("parameters") OrdersFbsPackageParameters parameters) {
        this.packageId = packageId;
        this.type = type;
        this.orderIds = orderIds;
        this.parameters = parameters;
    }

    public String packageId() {
        return this.packageId;
    }

    public OrdersFbsShipmentPackageType type() {
        return this.type;
    }

    public List<String> orderIds() {
        return this.orderIds;
    }

    public OrdersFbsPackageParameters parameters() {
        return this.parameters;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsPackageUpdateRequest)) {
            return false;
        }
        OrdersFbsPackageUpdateRequest other = (OrdersFbsPackageUpdateRequest) obj;
        return java.util.Objects.equals(this.packageId, other.packageId)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.orderIds, other.orderIds)
                && java.util.Objects.equals(this.parameters, other.parameters);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packageId, this.type, this.orderIds, this.parameters);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsPackageUpdateRequest[")
                .append("packageId=").append(this.packageId)
                .append(", type=").append(this.type)
                .append(", orderIds=").append(this.orderIds)
                .append(", parameters=").append(this.parameters)
                .append(']').toString();
    }

    public void validate() {
        if (packageId == null) {
            throw new IllegalArgumentException("OrdersFbsPackageUpdateRequest.packageId is required");
        }

        if (orderIds == null) {
            throw new IllegalArgumentException("OrdersFbsPackageUpdateRequest.orderIds is required");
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
        private OrdersFbsShipmentPackageType type;
        private List<String> orderIds;
        private OrdersFbsPackageParameters parameters;

        public Builder packageId(String value) {
            this.packageId = value;
            return this;
        }

        public Builder type(OrdersFbsShipmentPackageType value) {
            this.type = value;
            return this;
        }

        public Builder orderIds(List<String> value) {
            this.orderIds = value;
            return this;
        }

        public Builder parameters(OrdersFbsPackageParameters value) {
            this.parameters = value;
            return this;
        }

        public OrdersFbsPackageUpdateRequest build() {
            return new OrdersFbsPackageUpdateRequest(packageId, type, orderIds, parameters);
        }
    }
}
