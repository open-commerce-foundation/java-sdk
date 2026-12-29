package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderListItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("order_id")
    private final String orderId;
    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("merchant_location_id")
    private final String merchantLocationId;
    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("shipment_date")
    private final String shipmentDate;
    @JsonProperty("status")
    private final OrdersFbsOrderStatus status;
    @JsonProperty("payment")
    private final OrdersFbsOrderPayment payment;
    @JsonProperty("buyer_type")
    private final OrdersFbsBuyerType buyerType;
    @JsonProperty("legal_info")
    private final OrdersFbsOrderLegalInfo legalInfo;
    @JsonProperty("created_at")
    private final String createdAt;
    @JsonProperty("updated_at")
    private final String updatedAt;
    @JsonProperty("delivery")
    private final Delivery delivery;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("prices")
    private final List<OrdersFbsOrderProductPrice> prices;
    @JsonProperty("requirements")
    private final OrdersFbsOrderProductRequirements requirements;
    @JsonProperty("exemplars")
    private final List<OrdersFbsOrderExemplar> exemplars;
    @JsonProperty("status_history")
    private final List<OrdersFbsStatusHistoryItem> statusHistory;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderListItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("order_id") String orderId,
            @JsonProperty("location_id") String locationId,
            @JsonProperty("merchant_location_id") String merchantLocationId,
            @JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("shipment_date") String shipmentDate,
            @JsonProperty("status") OrdersFbsOrderStatus status,
            @JsonProperty("payment") OrdersFbsOrderPayment payment,
            @JsonProperty("buyer_type") OrdersFbsBuyerType buyerType,
            @JsonProperty("legal_info") OrdersFbsOrderLegalInfo legalInfo,
            @JsonProperty("created_at") String createdAt,
            @JsonProperty("updated_at") String updatedAt,
            @JsonProperty("delivery") Delivery delivery,
            @JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("name") String name,
            @JsonProperty("prices") List<OrdersFbsOrderProductPrice> prices,
            @JsonProperty("requirements") OrdersFbsOrderProductRequirements requirements,
            @JsonProperty("exemplars") List<OrdersFbsOrderExemplar> exemplars,
            @JsonProperty("status_history") List<OrdersFbsStatusHistoryItem> statusHistory) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.orderId = orderId;
        this.locationId = locationId;
        this.merchantLocationId = merchantLocationId;
        this.marketLocationId = marketLocationId;
        this.shipmentDate = shipmentDate;
        this.status = status;
        this.payment = payment;
        this.buyerType = buyerType;
        this.legalInfo = legalInfo;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.delivery = delivery;
        this.productId = productId;
        this.offerId = offerId;
        this.name = name;
        this.prices = prices;
        this.requirements = requirements;
        this.exemplars = exemplars;
        this.statusHistory = statusHistory;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public String orderId() {
        return this.orderId;
    }

    public String locationId() {
        return this.locationId;
    }

    public String merchantLocationId() {
        return this.merchantLocationId;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public String shipmentDate() {
        return this.shipmentDate;
    }

    public OrdersFbsOrderStatus status() {
        return this.status;
    }

    public OrdersFbsOrderPayment payment() {
        return this.payment;
    }

    public OrdersFbsBuyerType buyerType() {
        return this.buyerType;
    }

    public OrdersFbsOrderLegalInfo legalInfo() {
        return this.legalInfo;
    }

    public String createdAt() {
        return this.createdAt;
    }

    public String updatedAt() {
        return this.updatedAt;
    }

    public Delivery delivery() {
        return this.delivery;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public String name() {
        return this.name;
    }

    public List<OrdersFbsOrderProductPrice> prices() {
        return this.prices;
    }

    public OrdersFbsOrderProductRequirements requirements() {
        return this.requirements;
    }

    public List<OrdersFbsOrderExemplar> exemplars() {
        return this.exemplars;
    }

    public List<OrdersFbsStatusHistoryItem> statusHistory() {
        return this.statusHistory;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderListItem)) {
            return false;
        }
        OrdersFbsOrderListItem other = (OrdersFbsOrderListItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.orderId, other.orderId)
                && java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.merchantLocationId, other.merchantLocationId)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.shipmentDate, other.shipmentDate)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.payment, other.payment)
                && java.util.Objects.equals(this.buyerType, other.buyerType)
                && java.util.Objects.equals(this.legalInfo, other.legalInfo)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.delivery, other.delivery)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.prices, other.prices)
                && java.util.Objects.equals(this.requirements, other.requirements)
                && java.util.Objects.equals(this.exemplars, other.exemplars)
                && java.util.Objects.equals(this.statusHistory, other.statusHistory);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.orderId, this.locationId,
                this.merchantLocationId, this.marketLocationId, this.shipmentDate, this.status, this.payment,
                this.buyerType, this.legalInfo, this.createdAt, this.updatedAt, this.delivery, this.productId,
                this.offerId, this.name, this.prices, this.requirements, this.exemplars, this.statusHistory);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderListItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", orderId=").append(this.orderId)
                .append(", locationId=").append(this.locationId)
                .append(", merchantLocationId=").append(this.merchantLocationId)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(", shipmentDate=").append(this.shipmentDate)
                .append(", status=").append(this.status)
                .append(", payment=").append(this.payment)
                .append(", buyerType=").append(this.buyerType)
                .append(", legalInfo=").append(this.legalInfo)
                .append(", createdAt=").append(this.createdAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(", delivery=").append(this.delivery)
                .append(", productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", name=").append(this.name)
                .append(", prices=").append(this.prices)
                .append(", requirements=").append(this.requirements)
                .append(", exemplars=").append(this.exemplars)
                .append(", statusHistory=").append(this.statusHistory)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrdersFbsOrderListItem.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("OrdersFbsOrderListItem.clientOrderId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFbsOrderListItem.status is required");
        }

        if (payment != null) {
            payment.validate();
        }

        if (legalInfo != null) {
            legalInfo.validate();
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("OrdersFbsOrderListItem.createdAt is required");
        }

        if (updatedAt == null) {
            throw new IllegalArgumentException("OrdersFbsOrderListItem.updatedAt is required");
        }

        if (delivery == null) {
            throw new IllegalArgumentException("OrdersFbsOrderListItem.delivery is required");
        }
        if (delivery != null) {
            delivery.validate();
        }

        if (name == null) {
            throw new IllegalArgumentException("OrdersFbsOrderListItem.name is required");
        }

        if (prices == null) {
            throw new IllegalArgumentException("OrdersFbsOrderListItem.prices is required");
        }
        if (prices != null) {
            for (var item2 : prices) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (requirements != null) {
            requirements.validate();
        }

        if (exemplars != null) {
            for (var item2 : exemplars) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (statusHistory != null) {
            for (var item2 : statusHistory) {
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

        private String merchantOrderId;
        private String clientOrderId;
        private String orderId;
        private String locationId;
        private String merchantLocationId;
        private String marketLocationId;
        private String shipmentDate;
        private OrdersFbsOrderStatus status;
        private OrdersFbsOrderPayment payment;
        private OrdersFbsBuyerType buyerType;
        private OrdersFbsOrderLegalInfo legalInfo;
        private String createdAt;
        private String updatedAt;
        private Delivery delivery;
        private String productId;
        private String offerId;
        private String name;
        private List<OrdersFbsOrderProductPrice> prices;
        private OrdersFbsOrderProductRequirements requirements;
        private List<OrdersFbsOrderExemplar> exemplars;
        private List<OrdersFbsStatusHistoryItem> statusHistory;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder orderId(String value) {
            this.orderId = value;
            return this;
        }

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public Builder merchantLocationId(String value) {
            this.merchantLocationId = value;
            return this;
        }

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder shipmentDate(String value) {
            this.shipmentDate = value;
            return this;
        }

        public Builder status(OrdersFbsOrderStatus value) {
            this.status = value;
            return this;
        }

        public Builder payment(OrdersFbsOrderPayment value) {
            this.payment = value;
            return this;
        }

        public Builder buyerType(OrdersFbsBuyerType value) {
            this.buyerType = value;
            return this;
        }

        public Builder legalInfo(OrdersFbsOrderLegalInfo value) {
            this.legalInfo = value;
            return this;
        }

        public Builder createdAt(String value) {
            this.createdAt = value;
            return this;
        }

        public Builder updatedAt(String value) {
            this.updatedAt = value;
            return this;
        }

        public Builder delivery(Delivery value) {
            this.delivery = value;
            return this;
        }

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder prices(List<OrdersFbsOrderProductPrice> value) {
            this.prices = value;
            return this;
        }

        public Builder requirements(OrdersFbsOrderProductRequirements value) {
            this.requirements = value;
            return this;
        }

        public Builder exemplars(List<OrdersFbsOrderExemplar> value) {
            this.exemplars = value;
            return this;
        }

        public Builder statusHistory(List<OrdersFbsStatusHistoryItem> value) {
            this.statusHistory = value;
            return this;
        }

        public OrdersFbsOrderListItem build() {
            return new OrdersFbsOrderListItem(merchantOrderId, clientOrderId, orderId, locationId,
                    merchantLocationId, marketLocationId, shipmentDate, status, payment, buyerType, legalInfo,
                    createdAt, updatedAt, delivery, productId, offerId, name, prices, requirements, exemplars,
                    statusHistory);
        }
    }
}
