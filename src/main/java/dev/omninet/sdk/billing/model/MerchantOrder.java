package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class MerchantOrder {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("item")
    private final MerchantOrderItem item;
    @JsonProperty("merchant_price")
    private final Money merchantPrice;
    @JsonProperty("merchant_final_price")
    private final Money merchantFinalPrice;
    @JsonProperty("merchant_net_amount")
    private final Money merchantNetAmount;
    @JsonProperty("status")
    private final BillingOrderStatus status;
    @JsonProperty("status_changed_at")
    private final OffsetDateTime statusChangedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public MerchantOrder(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("item") MerchantOrderItem item,
            @JsonProperty("merchant_price") Money merchantPrice,
            @JsonProperty("merchant_final_price") Money merchantFinalPrice,
            @JsonProperty("merchant_net_amount") Money merchantNetAmount,
            @JsonProperty("status") BillingOrderStatus status,
            @JsonProperty("status_changed_at") OffsetDateTime statusChangedAt) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.item = item;
        this.merchantPrice = merchantPrice;
        this.merchantFinalPrice = merchantFinalPrice;
        this.merchantNetAmount = merchantNetAmount;
        this.status = status;
        this.statusChangedAt = statusChangedAt;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public MerchantOrderItem item() {
        return this.item;
    }

    public Money merchantPrice() {
        return this.merchantPrice;
    }

    public Money merchantFinalPrice() {
        return this.merchantFinalPrice;
    }

    public Money merchantNetAmount() {
        return this.merchantNetAmount;
    }

    public BillingOrderStatus status() {
        return this.status;
    }

    public OffsetDateTime statusChangedAt() {
        return this.statusChangedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MerchantOrder)) {
            return false;
        }
        MerchantOrder other = (MerchantOrder) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.item, other.item)
                && java.util.Objects.equals(this.merchantPrice, other.merchantPrice)
                && java.util.Objects.equals(this.merchantFinalPrice, other.merchantFinalPrice)
                && java.util.Objects.equals(this.merchantNetAmount, other.merchantNetAmount)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.statusChangedAt, other.statusChangedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.item, this.merchantPrice,
                this.merchantFinalPrice, this.merchantNetAmount, this.status, this.statusChangedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("MerchantOrder[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", item=").append(this.item)
                .append(", merchantPrice=").append(this.merchantPrice)
                .append(", merchantFinalPrice=").append(this.merchantFinalPrice)
                .append(", merchantNetAmount=").append(this.merchantNetAmount)
                .append(", status=").append(this.status)
                .append(", statusChangedAt=").append(this.statusChangedAt)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("MerchantOrder.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("MerchantOrder.clientOrderId is required");
        }

        if (item == null) {
            throw new IllegalArgumentException("MerchantOrder.item is required");
        }
        if (item != null) {
            item.validate();
        }

        if (merchantPrice == null) {
            throw new IllegalArgumentException("MerchantOrder.merchantPrice is required");
        }
        if (merchantPrice != null) {
            merchantPrice.validate();
        }

        if (merchantFinalPrice == null) {
            throw new IllegalArgumentException("MerchantOrder.merchantFinalPrice is required");
        }
        if (merchantFinalPrice != null) {
            merchantFinalPrice.validate();
        }

        if (merchantNetAmount == null) {
            throw new IllegalArgumentException("MerchantOrder.merchantNetAmount is required");
        }
        if (merchantNetAmount != null) {
            merchantNetAmount.validate();
        }

        if (status == null) {
            throw new IllegalArgumentException("MerchantOrder.status is required");
        }

        if (statusChangedAt == null) {
            throw new IllegalArgumentException("MerchantOrder.statusChangedAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String clientOrderId;
        private MerchantOrderItem item;
        private Money merchantPrice;
        private Money merchantFinalPrice;
        private Money merchantNetAmount;
        private BillingOrderStatus status;
        private OffsetDateTime statusChangedAt;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder item(MerchantOrderItem value) {
            this.item = value;
            return this;
        }

        public Builder merchantPrice(Money value) {
            this.merchantPrice = value;
            return this;
        }

        public Builder merchantFinalPrice(Money value) {
            this.merchantFinalPrice = value;
            return this;
        }

        public Builder merchantNetAmount(Money value) {
            this.merchantNetAmount = value;
            return this;
        }

        public Builder status(BillingOrderStatus value) {
            this.status = value;
            return this;
        }

        public Builder statusChangedAt(OffsetDateTime value) {
            this.statusChangedAt = value;
            return this;
        }

        public MerchantOrder build() {
            return new MerchantOrder(merchantOrderId, clientOrderId, item, merchantPrice, merchantFinalPrice,
                    merchantNetAmount, status, statusChangedAt);
        }
    }
}
