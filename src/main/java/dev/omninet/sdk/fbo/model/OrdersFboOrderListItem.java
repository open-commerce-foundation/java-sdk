package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFboOrderListItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("status")
    private final OrdersFboOrderStatus status;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;
    @JsonProperty("delivery")
    private final DeliveryFbo delivery;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("product_name")
    private final String productName;
    @JsonProperty("prices")
    private final List<OrdersFboOrderProductPrice> prices;
    @JsonProperty("payment")
    private final OrdersFboOrderPayment payment;
    @JsonProperty("status_history")
    private final List<OrdersFboOrderStatusHistoryItem> statusHistory;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFboOrderListItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("status") OrdersFboOrderStatus status,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt,
            @JsonProperty("delivery") DeliveryFbo delivery,
            @JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("product_name") String productName,
            @JsonProperty("prices") List<OrdersFboOrderProductPrice> prices,
            @JsonProperty("payment") OrdersFboOrderPayment payment,
            @JsonProperty("status_history") List<OrdersFboOrderStatusHistoryItem> statusHistory) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.marketLocationId = marketLocationId;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.delivery = delivery;
        this.productId = productId;
        this.offerId = offerId;
        this.productName = productName;
        this.prices = prices;
        this.payment = payment;
        this.statusHistory = statusHistory;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public OrdersFboOrderStatus status() {
        return this.status;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    public DeliveryFbo delivery() {
        return this.delivery;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public String productName() {
        return this.productName;
    }

    public List<OrdersFboOrderProductPrice> prices() {
        return this.prices;
    }

    public OrdersFboOrderPayment payment() {
        return this.payment;
    }

    public List<OrdersFboOrderStatusHistoryItem> statusHistory() {
        return this.statusHistory;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFboOrderListItem)) {
            return false;
        }
        OrdersFboOrderListItem other = (OrdersFboOrderListItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.delivery, other.delivery)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.productName, other.productName)
                && java.util.Objects.equals(this.prices, other.prices)
                && java.util.Objects.equals(this.payment, other.payment)
                && java.util.Objects.equals(this.statusHistory, other.statusHistory);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.marketLocationId,
                this.status, this.createdAt, this.updatedAt, this.delivery, this.productId, this.offerId,
                this.productName, this.prices, this.payment, this.statusHistory);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFboOrderListItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(", status=").append(this.status)
                .append(", createdAt=").append(this.createdAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(", delivery=").append(this.delivery)
                .append(", productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", productName=").append(this.productName)
                .append(", prices=").append(this.prices)
                .append(", payment=").append(this.payment)
                .append(", statusHistory=").append(this.statusHistory)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrdersFboOrderListItem.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("OrdersFboOrderListItem.clientOrderId is required");
        }

        if (marketLocationId == null) {
            throw new IllegalArgumentException("OrdersFboOrderListItem.marketLocationId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFboOrderListItem.status is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("OrdersFboOrderListItem.createdAt is required");
        }

        if (updatedAt == null) {
            throw new IllegalArgumentException("OrdersFboOrderListItem.updatedAt is required");
        }

        if (delivery == null) {
            throw new IllegalArgumentException("OrdersFboOrderListItem.delivery is required");
        }
        if (delivery != null) {
            delivery.validate();
        }

        if (productId == null) {
            throw new IllegalArgumentException("OrdersFboOrderListItem.productId is required");
        }

        if (offerId == null) {
            throw new IllegalArgumentException("OrdersFboOrderListItem.offerId is required");
        }

        if (productName == null) {
            throw new IllegalArgumentException("OrdersFboOrderListItem.productName is required");
        }

        if (prices == null) {
            throw new IllegalArgumentException("OrdersFboOrderListItem.prices is required");
        }
        if (prices != null) {
            for (var item2 : prices) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (payment != null) {
            payment.validate();
        }

        if (statusHistory == null) {
            throw new IllegalArgumentException("OrdersFboOrderListItem.statusHistory is required");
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
        private String marketLocationId;
        private OrdersFboOrderStatus status;
        private OffsetDateTime createdAt;
        private OffsetDateTime updatedAt;
        private DeliveryFbo delivery;
        private String productId;
        private String offerId;
        private String productName;
        private List<OrdersFboOrderProductPrice> prices;
        private OrdersFboOrderPayment payment;
        private List<OrdersFboOrderStatusHistoryItem> statusHistory;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder status(OrdersFboOrderStatus value) {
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

        public Builder delivery(DeliveryFbo value) {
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

        public Builder productName(String value) {
            this.productName = value;
            return this;
        }

        public Builder prices(List<OrdersFboOrderProductPrice> value) {
            this.prices = value;
            return this;
        }

        public Builder payment(OrdersFboOrderPayment value) {
            this.payment = value;
            return this;
        }

        public Builder statusHistory(List<OrdersFboOrderStatusHistoryItem> value) {
            this.statusHistory = value;
            return this;
        }

        public OrdersFboOrderListItem build() {
            return new OrdersFboOrderListItem(merchantOrderId, clientOrderId, marketLocationId, status,
                    createdAt, updatedAt, delivery, productId, offerId, productName, prices, payment,
                    statusHistory);
        }
    }
}
