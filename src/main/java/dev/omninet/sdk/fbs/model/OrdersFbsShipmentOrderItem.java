package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentOrderItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("status")
    private final OrdersFbsOrderStatus status;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentOrderItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("status") OrdersFbsOrderStatus status) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.status = status;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public OrdersFbsOrderStatus status() {
        return this.status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentOrderItem)) {
            return false;
        }
        OrdersFbsShipmentOrderItem other = (OrdersFbsShipmentOrderItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.status, other.status);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.status);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentOrderItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", status=").append(this.status)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentOrderItem.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentOrderItem.clientOrderId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentOrderItem.status is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String clientOrderId;
        private OrdersFbsOrderStatus status;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder status(OrdersFbsOrderStatus value) {
            this.status = value;
            return this;
        }

        public OrdersFbsShipmentOrderItem build() {
            return new OrdersFbsShipmentOrderItem(merchantOrderId, clientOrderId, status);
        }
    }
}
