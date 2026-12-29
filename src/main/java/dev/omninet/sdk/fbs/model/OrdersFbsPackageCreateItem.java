package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsPackageCreateItem {

    @JsonProperty("type")
    private final OrdersFbsShipmentPackageType type;
    @JsonProperty("order_ids")
    private final List<String> orderIds;
    @JsonProperty("parameters")
    private final OrdersFbsPackageParameters parameters;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsPackageCreateItem(@JsonProperty("type") OrdersFbsShipmentPackageType type,
            @JsonProperty("order_ids") List<String> orderIds,
            @JsonProperty("parameters") OrdersFbsPackageParameters parameters) {
        this.type = type;
        this.orderIds = orderIds;
        this.parameters = parameters;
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
        if (!(obj instanceof OrdersFbsPackageCreateItem)) {
            return false;
        }
        OrdersFbsPackageCreateItem other = (OrdersFbsPackageCreateItem) obj;
        return java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.orderIds, other.orderIds)
                && java.util.Objects.equals(this.parameters, other.parameters);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.type, this.orderIds, this.parameters);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsPackageCreateItem[")
                .append("type=").append(this.type)
                .append(", orderIds=").append(this.orderIds)
                .append(", parameters=").append(this.parameters)
                .append(']').toString();
    }

    public void validate() {
        if (type == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateItem.type is required");
        }

        if (parameters != null) {
            parameters.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OrdersFbsShipmentPackageType type;
        private List<String> orderIds;
        private OrdersFbsPackageParameters parameters;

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

        public OrdersFbsPackageCreateItem build() {
            return new OrdersFbsPackageCreateItem(type, orderIds, parameters);
        }
    }
}
