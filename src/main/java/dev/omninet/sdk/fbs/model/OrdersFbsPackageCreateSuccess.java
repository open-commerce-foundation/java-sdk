package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsPackageCreateSuccess {

    @JsonProperty("index")
    private final Integer index;
    @JsonProperty("package_id")
    private final String packageId;
    @JsonProperty("type")
    private final OrdersFbsShipmentPackageType type;
    @JsonProperty("status")
    private final OrdersFbsShipmentPackageStatus status;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;
    @JsonProperty("order_ids")
    private final List<String> orderIds;
    @JsonProperty("parameters")
    private final OrdersFbsPackageParameters parameters;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsPackageCreateSuccess(@JsonProperty("index") Integer index,
            @JsonProperty("package_id") String packageId,
            @JsonProperty("type") OrdersFbsShipmentPackageType type,
            @JsonProperty("status") OrdersFbsShipmentPackageStatus status,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt,
            @JsonProperty("order_ids") List<String> orderIds,
            @JsonProperty("parameters") OrdersFbsPackageParameters parameters) {
        this.index = index;
        this.packageId = packageId;
        this.type = type;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.orderIds = orderIds;
        this.parameters = parameters;
    }

    public Integer index() {
        return this.index;
    }

    public String packageId() {
        return this.packageId;
    }

    public OrdersFbsShipmentPackageType type() {
        return this.type;
    }

    public OrdersFbsShipmentPackageStatus status() {
        return this.status;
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

    public OrdersFbsPackageParameters parameters() {
        return this.parameters;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsPackageCreateSuccess)) {
            return false;
        }
        OrdersFbsPackageCreateSuccess other = (OrdersFbsPackageCreateSuccess) obj;
        return java.util.Objects.equals(this.index, other.index)
                && java.util.Objects.equals(this.packageId, other.packageId)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.orderIds, other.orderIds)
                && java.util.Objects.equals(this.parameters, other.parameters);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.index, this.packageId, this.type, this.status, this.createdAt,
                this.updatedAt, this.orderIds, this.parameters);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsPackageCreateSuccess[")
                .append("index=").append(this.index)
                .append(", packageId=").append(this.packageId)
                .append(", type=").append(this.type)
                .append(", status=").append(this.status)
                .append(", createdAt=").append(this.createdAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(", orderIds=").append(this.orderIds)
                .append(", parameters=").append(this.parameters)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");

    public void validate() {
        if (index == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateSuccess.index is required");
        }
        if (index != null && BigDecimal.valueOf(index.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("index minimum 0");
        }

        if (packageId == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateSuccess.packageId is required");
        }

        if (type == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateSuccess.type is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateSuccess.status is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateSuccess.createdAt is required");
        }

        if (updatedAt == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateSuccess.updatedAt is required");
        }

        if (orderIds != null && orderIds.size() < 1) {
            throw new IllegalArgumentException("orderIds minItems 1");
        }

        if (parameters != null) {
            parameters.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Integer index;
        private String packageId;
        private OrdersFbsShipmentPackageType type;
        private OrdersFbsShipmentPackageStatus status;
        private OffsetDateTime createdAt;
        private OffsetDateTime updatedAt;
        private List<String> orderIds;
        private OrdersFbsPackageParameters parameters;

        public Builder index(Integer value) {
            this.index = value;
            return this;
        }

        public Builder packageId(String value) {
            this.packageId = value;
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

        public Builder parameters(OrdersFbsPackageParameters value) {
            this.parameters = value;
            return this;
        }

        public OrdersFbsPackageCreateSuccess build() {
            return new OrdersFbsPackageCreateSuccess(index, packageId, type, status, createdAt, updatedAt,
                    orderIds, parameters);
        }
    }
}
