package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderListItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("status")
    private final OrderDbsStatus status;
    @JsonProperty("payment")
    private final OrderPayment payment;
    @JsonProperty("actions")
    private final List<OrderAction> actions;
    @JsonProperty("handover_code")
    private final String handoverCode;
    @JsonProperty("customer")
    private final OrderPostingCustomer customer;
    @JsonProperty("recipient")
    private final OrderListRecipient recipient;
    @JsonProperty("buyer_type")
    private final OrderBuyerType buyerType;
    @JsonProperty("legal_info")
    private final OrderLegalInfo legalInfo;
    @JsonProperty("delivery")
    private final Delivery delivery;
    @JsonProperty("item_type")
    private final OrderListItemType itemType;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("linked_merchant_order_ids")
    private final List<String> linkedMerchantOrderIds;
    @JsonProperty("product_name")
    private final String productName;
    @JsonProperty("prices")
    private final List<OrderListLinePrice> prices;
    @JsonProperty("exemplar")
    private final OrderExemplar exemplar;
    @JsonProperty("requirements")
    private final OrderPostingRequirements requirements;
    @JsonProperty("prr_option")
    private final String prrOption;
    @JsonProperty("status_history")
    private final List<OrderStatusHistory> statusHistory;
    @JsonProperty("delivery_date_history")
    private final List<OrderDeliveryDateHistory> deliveryDateHistory;
    @JsonProperty("delivery_date")
    private final OrderListDeliveryDate deliveryDate;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderListItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("location_id") String locationId,
            @JsonProperty("status") OrderDbsStatus status,
            @JsonProperty("payment") OrderPayment payment,
            @JsonProperty("actions") List<OrderAction> actions,
            @JsonProperty("handover_code") String handoverCode,
            @JsonProperty("customer") OrderPostingCustomer customer,
            @JsonProperty("recipient") OrderListRecipient recipient,
            @JsonProperty("buyer_type") OrderBuyerType buyerType,
            @JsonProperty("legal_info") OrderLegalInfo legalInfo,
            @JsonProperty("delivery") Delivery delivery,
            @JsonProperty("item_type") OrderListItemType itemType,
            @JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("linked_merchant_order_ids") List<String> linkedMerchantOrderIds,
            @JsonProperty("product_name") String productName,
            @JsonProperty("prices") List<OrderListLinePrice> prices,
            @JsonProperty("exemplar") OrderExemplar exemplar,
            @JsonProperty("requirements") OrderPostingRequirements requirements,
            @JsonProperty("prr_option") String prrOption,
            @JsonProperty("status_history") List<OrderStatusHistory> statusHistory,
            @JsonProperty("delivery_date_history") List<OrderDeliveryDateHistory> deliveryDateHistory,
            @JsonProperty("delivery_date") OrderListDeliveryDate deliveryDate,
            @JsonProperty("created_at") OffsetDateTime createdAt) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.locationId = locationId;
        this.status = status;
        this.payment = payment;
        this.actions = actions;
        this.handoverCode = handoverCode;
        this.customer = customer;
        this.recipient = recipient;
        this.buyerType = buyerType;
        this.legalInfo = legalInfo;
        this.delivery = delivery;
        this.itemType = itemType;
        this.productId = productId;
        this.offerId = offerId;
        this.linkedMerchantOrderIds = linkedMerchantOrderIds;
        this.productName = productName;
        this.prices = prices;
        this.exemplar = exemplar;
        this.requirements = requirements;
        this.prrOption = prrOption;
        this.statusHistory = statusHistory;
        this.deliveryDateHistory = deliveryDateHistory;
        this.deliveryDate = deliveryDate;
        this.createdAt = createdAt;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public String locationId() {
        return this.locationId;
    }

    public OrderDbsStatus status() {
        return this.status;
    }

    public OrderPayment payment() {
        return this.payment;
    }

    public List<OrderAction> actions() {
        return this.actions;
    }

    public String handoverCode() {
        return this.handoverCode;
    }

    public OrderPostingCustomer customer() {
        return this.customer;
    }

    public OrderListRecipient recipient() {
        return this.recipient;
    }

    public OrderBuyerType buyerType() {
        return this.buyerType;
    }

    public OrderLegalInfo legalInfo() {
        return this.legalInfo;
    }

    public Delivery delivery() {
        return this.delivery;
    }

    public OrderListItemType itemType() {
        return this.itemType;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public List<String> linkedMerchantOrderIds() {
        return this.linkedMerchantOrderIds;
    }

    public String productName() {
        return this.productName;
    }

    public List<OrderListLinePrice> prices() {
        return this.prices;
    }

    public OrderExemplar exemplar() {
        return this.exemplar;
    }

    public OrderPostingRequirements requirements() {
        return this.requirements;
    }

    public String prrOption() {
        return this.prrOption;
    }

    public List<OrderStatusHistory> statusHistory() {
        return this.statusHistory;
    }

    public List<OrderDeliveryDateHistory> deliveryDateHistory() {
        return this.deliveryDateHistory;
    }

    public OrderListDeliveryDate deliveryDate() {
        return this.deliveryDate;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderListItem)) {
            return false;
        }
        OrderListItem other = (OrderListItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.payment, other.payment)
                && java.util.Objects.equals(this.actions, other.actions)
                && java.util.Objects.equals(this.handoverCode, other.handoverCode)
                && java.util.Objects.equals(this.customer, other.customer)
                && java.util.Objects.equals(this.recipient, other.recipient)
                && java.util.Objects.equals(this.buyerType, other.buyerType)
                && java.util.Objects.equals(this.legalInfo, other.legalInfo)
                && java.util.Objects.equals(this.delivery, other.delivery)
                && java.util.Objects.equals(this.itemType, other.itemType)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.linkedMerchantOrderIds, other.linkedMerchantOrderIds)
                && java.util.Objects.equals(this.productName, other.productName)
                && java.util.Objects.equals(this.prices, other.prices)
                && java.util.Objects.equals(this.exemplar, other.exemplar)
                && java.util.Objects.equals(this.requirements, other.requirements)
                && java.util.Objects.equals(this.prrOption, other.prrOption)
                && java.util.Objects.equals(this.statusHistory, other.statusHistory)
                && java.util.Objects.equals(this.deliveryDateHistory, other.deliveryDateHistory)
                && java.util.Objects.equals(this.deliveryDate, other.deliveryDate)
                && java.util.Objects.equals(this.createdAt, other.createdAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.locationId, this.status,
                this.payment, this.actions, this.handoverCode, this.customer, this.recipient, this.buyerType,
                this.legalInfo, this.delivery, this.itemType, this.productId, this.offerId,
                this.linkedMerchantOrderIds, this.productName, this.prices, this.exemplar, this.requirements,
                this.prrOption, this.statusHistory, this.deliveryDateHistory, this.deliveryDate,
                this.createdAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderListItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", locationId=").append(this.locationId)
                .append(", status=").append(this.status)
                .append(", payment=").append(this.payment)
                .append(", actions=").append(this.actions)
                .append(", handoverCode=").append(this.handoverCode)
                .append(", customer=").append(this.customer)
                .append(", recipient=").append(this.recipient)
                .append(", buyerType=").append(this.buyerType)
                .append(", legalInfo=").append(this.legalInfo)
                .append(", delivery=").append(this.delivery)
                .append(", itemType=").append(this.itemType)
                .append(", productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", linkedMerchantOrderIds=").append(this.linkedMerchantOrderIds)
                .append(", productName=").append(this.productName)
                .append(", prices=").append(this.prices)
                .append(", exemplar=").append(this.exemplar)
                .append(", requirements=").append(this.requirements)
                .append(", prrOption=").append(this.prrOption)
                .append(", statusHistory=").append(this.statusHistory)
                .append(", deliveryDateHistory=").append(this.deliveryDateHistory)
                .append(", deliveryDate=").append(this.deliveryDate)
                .append(", createdAt=").append(this.createdAt)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrderListItem.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("OrderListItem.clientOrderId is required");
        }

        if (locationId == null) {
            throw new IllegalArgumentException("OrderListItem.locationId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrderListItem.status is required");
        }

        if (payment != null) {
            payment.validate();
        }

        if (actions != null) {
            for (var item2 : actions) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (customer == null) {
            throw new IllegalArgumentException("OrderListItem.customer is required");
        }
        if (customer != null) {
            customer.validate();
        }

        if (recipient != null) {
            recipient.validate();
        }

        if (legalInfo != null) {
            legalInfo.validate();
        }

        if (delivery == null) {
            throw new IllegalArgumentException("OrderListItem.delivery is required");
        }
        if (delivery != null) {
            delivery.validate();
        }

        if (productName == null) {
            throw new IllegalArgumentException("OrderListItem.productName is required");
        }

        if (prices == null) {
            throw new IllegalArgumentException("OrderListItem.prices is required");
        }
        if (prices != null) {
            for (var item2 : prices) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (exemplar != null) {
            exemplar.validate();
        }

        if (requirements != null) {
            requirements.validate();
        }

        if (statusHistory != null) {
            for (var item2 : statusHistory) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (deliveryDateHistory != null) {
            for (var item2 : deliveryDateHistory) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (deliveryDate == null) {
            throw new IllegalArgumentException("OrderListItem.deliveryDate is required");
        }
        if (deliveryDate != null) {
            deliveryDate.validate();
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("OrderListItem.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String clientOrderId;
        private String locationId;
        private OrderDbsStatus status;
        private OrderPayment payment;
        private List<OrderAction> actions;
        private String handoverCode;
        private OrderPostingCustomer customer;
        private OrderListRecipient recipient;
        private OrderBuyerType buyerType;
        private OrderLegalInfo legalInfo;
        private Delivery delivery;
        private OrderListItemType itemType;
        private String productId;
        private String offerId;
        private List<String> linkedMerchantOrderIds;
        private String productName;
        private List<OrderListLinePrice> prices;
        private OrderExemplar exemplar;
        private OrderPostingRequirements requirements;
        private String prrOption;
        private List<OrderStatusHistory> statusHistory;
        private List<OrderDeliveryDateHistory> deliveryDateHistory;
        private OrderListDeliveryDate deliveryDate;
        private OffsetDateTime createdAt;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public Builder status(OrderDbsStatus value) {
            this.status = value;
            return this;
        }

        public Builder payment(OrderPayment value) {
            this.payment = value;
            return this;
        }

        public Builder actions(List<OrderAction> value) {
            this.actions = value;
            return this;
        }

        public Builder handoverCode(String value) {
            this.handoverCode = value;
            return this;
        }

        public Builder customer(OrderPostingCustomer value) {
            this.customer = value;
            return this;
        }

        public Builder recipient(OrderListRecipient value) {
            this.recipient = value;
            return this;
        }

        public Builder buyerType(OrderBuyerType value) {
            this.buyerType = value;
            return this;
        }

        public Builder legalInfo(OrderLegalInfo value) {
            this.legalInfo = value;
            return this;
        }

        public Builder delivery(Delivery value) {
            this.delivery = value;
            return this;
        }

        public Builder itemType(OrderListItemType value) {
            this.itemType = value;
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

        public Builder linkedMerchantOrderIds(List<String> value) {
            this.linkedMerchantOrderIds = value;
            return this;
        }

        public Builder productName(String value) {
            this.productName = value;
            return this;
        }

        public Builder prices(List<OrderListLinePrice> value) {
            this.prices = value;
            return this;
        }

        public Builder exemplar(OrderExemplar value) {
            this.exemplar = value;
            return this;
        }

        public Builder requirements(OrderPostingRequirements value) {
            this.requirements = value;
            return this;
        }

        public Builder prrOption(String value) {
            this.prrOption = value;
            return this;
        }

        public Builder statusHistory(List<OrderStatusHistory> value) {
            this.statusHistory = value;
            return this;
        }

        public Builder deliveryDateHistory(List<OrderDeliveryDateHistory> value) {
            this.deliveryDateHistory = value;
            return this;
        }

        public Builder deliveryDate(OrderListDeliveryDate value) {
            this.deliveryDate = value;
            return this;
        }

        public Builder createdAt(OffsetDateTime value) {
            this.createdAt = value;
            return this;
        }

        public OrderListItem build() {
            return new OrderListItem(merchantOrderId, clientOrderId, locationId, status, payment, actions,
                    handoverCode, customer, recipient, buyerType, legalInfo, delivery, itemType, productId,
                    offerId, linkedMerchantOrderIds, productName, prices, exemplar, requirements, prrOption,
                    statusHistory, deliveryDateHistory, deliveryDate, createdAt);
        }
    }
}
