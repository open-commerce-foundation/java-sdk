package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DeliveryEnvelope {

    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("merchant_order_ids")
    private final List<String> merchantOrderIds;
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
    public DeliveryEnvelope(@JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("merchant_order_ids") List<String> merchantOrderIds,
            @JsonProperty("merchant_price") Money merchantPrice,
            @JsonProperty("merchant_final_price") Money merchantFinalPrice,
            @JsonProperty("merchant_net_amount") Money merchantNetAmount,
            @JsonProperty("status") BillingOrderStatus status,
            @JsonProperty("status_changed_at") OffsetDateTime statusChangedAt) {
        this.clientOrderId = clientOrderId;
        this.merchantOrderIds = merchantOrderIds;
        this.merchantPrice = merchantPrice;
        this.merchantFinalPrice = merchantFinalPrice;
        this.merchantNetAmount = merchantNetAmount;
        this.status = status;
        this.statusChangedAt = statusChangedAt;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public List<String> merchantOrderIds() {
        return this.merchantOrderIds;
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
        if (!(obj instanceof DeliveryEnvelope)) {
            return false;
        }
        DeliveryEnvelope other = (DeliveryEnvelope) obj;
        return java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.merchantOrderIds, other.merchantOrderIds)
                && java.util.Objects.equals(this.merchantPrice, other.merchantPrice)
                && java.util.Objects.equals(this.merchantFinalPrice, other.merchantFinalPrice)
                && java.util.Objects.equals(this.merchantNetAmount, other.merchantNetAmount)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.statusChangedAt, other.statusChangedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.clientOrderId, this.merchantOrderIds, this.merchantPrice,
                this.merchantFinalPrice, this.merchantNetAmount, this.status, this.statusChangedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("DeliveryEnvelope[")
                .append("clientOrderId=").append(this.clientOrderId)
                .append(", merchantOrderIds=").append(this.merchantOrderIds)
                .append(", merchantPrice=").append(this.merchantPrice)
                .append(", merchantFinalPrice=").append(this.merchantFinalPrice)
                .append(", merchantNetAmount=").append(this.merchantNetAmount)
                .append(", status=").append(this.status)
                .append(", statusChangedAt=").append(this.statusChangedAt)
                .append(']').toString();
    }

    public void validate() {
        if (clientOrderId == null) {
            throw new IllegalArgumentException("DeliveryEnvelope.clientOrderId is required");
        }

        if (merchantOrderIds == null) {
            throw new IllegalArgumentException("DeliveryEnvelope.merchantOrderIds is required");
        }
        if (merchantOrderIds != null && merchantOrderIds.size() < 1) {
            throw new IllegalArgumentException("merchantOrderIds minItems 1");
        }

        if (merchantPrice == null) {
            throw new IllegalArgumentException("DeliveryEnvelope.merchantPrice is required");
        }
        if (merchantPrice != null) {
            merchantPrice.validate();
        }

        if (merchantFinalPrice == null) {
            throw new IllegalArgumentException("DeliveryEnvelope.merchantFinalPrice is required");
        }
        if (merchantFinalPrice != null) {
            merchantFinalPrice.validate();
        }

        if (merchantNetAmount == null) {
            throw new IllegalArgumentException("DeliveryEnvelope.merchantNetAmount is required");
        }
        if (merchantNetAmount != null) {
            merchantNetAmount.validate();
        }

        if (status == null) {
            throw new IllegalArgumentException("DeliveryEnvelope.status is required");
        }

        if (statusChangedAt == null) {
            throw new IllegalArgumentException("DeliveryEnvelope.statusChangedAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String clientOrderId;
        private List<String> merchantOrderIds;
        private Money merchantPrice;
        private Money merchantFinalPrice;
        private Money merchantNetAmount;
        private BillingOrderStatus status;
        private OffsetDateTime statusChangedAt;

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder merchantOrderIds(List<String> value) {
            this.merchantOrderIds = value;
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

        public DeliveryEnvelope build() {
            return new DeliveryEnvelope(clientOrderId, merchantOrderIds, merchantPrice, merchantFinalPrice,
                    merchantNetAmount, status, statusChangedAt);
        }
    }
}
