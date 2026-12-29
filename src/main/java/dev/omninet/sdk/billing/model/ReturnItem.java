package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnItem {

    @JsonProperty("return_id")
    private final String returnId;
    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("item")
    private final MerchantOrderItem item;
    @JsonProperty("status")
    private final BillingOrderStatus status;
    @JsonProperty("status_changed_at")
    private final OffsetDateTime statusChangedAt;
    @JsonProperty("merchant_net_amount")
    private final Money merchantNetAmount;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnItem(@JsonProperty("return_id") String returnId,
            @JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("item") MerchantOrderItem item,
            @JsonProperty("status") BillingOrderStatus status,
            @JsonProperty("status_changed_at") OffsetDateTime statusChangedAt,
            @JsonProperty("merchant_net_amount") Money merchantNetAmount) {
        this.returnId = returnId;
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.item = item;
        this.status = status;
        this.statusChangedAt = statusChangedAt;
        this.merchantNetAmount = merchantNetAmount;
    }

    public String returnId() {
        return this.returnId;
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

    public BillingOrderStatus status() {
        return this.status;
    }

    public OffsetDateTime statusChangedAt() {
        return this.statusChangedAt;
    }

    public Money merchantNetAmount() {
        return this.merchantNetAmount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnItem)) {
            return false;
        }
        ReturnItem other = (ReturnItem) obj;
        return java.util.Objects.equals(this.returnId, other.returnId)
                && java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.item, other.item)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.statusChangedAt, other.statusChangedAt)
                && java.util.Objects.equals(this.merchantNetAmount, other.merchantNetAmount);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.returnId, this.merchantOrderId, this.clientOrderId, this.item,
                this.status, this.statusChangedAt, this.merchantNetAmount);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnItem[")
                .append("returnId=").append(this.returnId)
                .append(", merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", item=").append(this.item)
                .append(", status=").append(this.status)
                .append(", statusChangedAt=").append(this.statusChangedAt)
                .append(", merchantNetAmount=").append(this.merchantNetAmount)
                .append(']').toString();
    }

    public void validate() {
        if (returnId == null) {
            throw new IllegalArgumentException("ReturnItem.returnId is required");
        }

        if (merchantOrderId == null) {
            throw new IllegalArgumentException("ReturnItem.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("ReturnItem.clientOrderId is required");
        }

        if (item == null) {
            throw new IllegalArgumentException("ReturnItem.item is required");
        }
        if (item != null) {
            item.validate();
        }

        if (status == null) {
            throw new IllegalArgumentException("ReturnItem.status is required");
        }

        if (statusChangedAt == null) {
            throw new IllegalArgumentException("ReturnItem.statusChangedAt is required");
        }

        if (merchantNetAmount == null) {
            throw new IllegalArgumentException("ReturnItem.merchantNetAmount is required");
        }
        if (merchantNetAmount != null) {
            merchantNetAmount.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String returnId;
        private String merchantOrderId;
        private String clientOrderId;
        private MerchantOrderItem item;
        private BillingOrderStatus status;
        private OffsetDateTime statusChangedAt;
        private Money merchantNetAmount;

        public Builder returnId(String value) {
            this.returnId = value;
            return this;
        }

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

        public Builder status(BillingOrderStatus value) {
            this.status = value;
            return this;
        }

        public Builder statusChangedAt(OffsetDateTime value) {
            this.statusChangedAt = value;
            return this;
        }

        public Builder merchantNetAmount(Money value) {
            this.merchantNetAmount = value;
            return this;
        }

        public ReturnItem build() {
            return new ReturnItem(returnId, merchantOrderId, clientOrderId, item, status, statusChangedAt,
                    merchantNetAmount);
        }
    }
}
