package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentDetails {

    @JsonProperty("shipment")
    private final OrdersFbsShipmentListItem shipment;
    @JsonProperty("orders")
    private final List<OrdersFbsShipmentOrderItem> orders;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentDetails(@JsonProperty("shipment") OrdersFbsShipmentListItem shipment,
            @JsonProperty("orders") List<OrdersFbsShipmentOrderItem> orders) {
        this.shipment = shipment;
        this.orders = orders;
    }

    public OrdersFbsShipmentListItem shipment() {
        return this.shipment;
    }

    public List<OrdersFbsShipmentOrderItem> orders() {
        return this.orders;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentDetails)) {
            return false;
        }
        OrdersFbsShipmentDetails other = (OrdersFbsShipmentDetails) obj;
        return java.util.Objects.equals(this.shipment, other.shipment)
                && java.util.Objects.equals(this.orders, other.orders);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipment, this.orders);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentDetails[")
                .append("shipment=").append(this.shipment)
                .append(", orders=").append(this.orders)
                .append(']').toString();
    }

    public void validate() {
        if (shipment == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentDetails.shipment is required");
        }
        if (shipment != null) {
            shipment.validate();
        }

        if (orders == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentDetails.orders is required");
        }
        if (orders != null) {
            for (var item2 : orders) {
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

        private OrdersFbsShipmentListItem shipment;
        private List<OrdersFbsShipmentOrderItem> orders;

        public Builder shipment(OrdersFbsShipmentListItem value) {
            this.shipment = value;
            return this;
        }

        public Builder orders(List<OrdersFbsShipmentOrderItem> value) {
            this.orders = value;
            return this;
        }

        public OrdersFbsShipmentDetails build() {
            return new OrdersFbsShipmentDetails(shipment, orders);
        }
    }
}
