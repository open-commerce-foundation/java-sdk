package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderDeliveryCostDelivery {

    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("merchant_order_ids")
    private final List<String> merchantOrderIds;
    @JsonProperty("delivery_type")
    private final DeliveryType deliveryType;
    @JsonProperty("price")
    private final Long price;
    @JsonProperty("currency")
    private final CommonCurrency currency;
    @JsonProperty("vat")
    private final CommonVat vat;
    @JsonProperty("calculation_mode")
    private final DeliveryOptionCalculationMode calculationMode;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderDeliveryCostDelivery(@JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("merchant_order_ids") List<String> merchantOrderIds,
            @JsonProperty("delivery_type") DeliveryType deliveryType,
            @JsonProperty("price") Long price,
            @JsonProperty("currency") CommonCurrency currency,
            @JsonProperty("vat") CommonVat vat,
            @JsonProperty("calculation_mode") DeliveryOptionCalculationMode calculationMode) {
        this.clientOrderId = clientOrderId;
        this.merchantOrderIds = merchantOrderIds;
        this.deliveryType = deliveryType;
        this.price = price;
        this.currency = currency;
        this.vat = vat;
        this.calculationMode = calculationMode;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public List<String> merchantOrderIds() {
        return this.merchantOrderIds;
    }

    public DeliveryType deliveryType() {
        return this.deliveryType;
    }

    public Long price() {
        return this.price;
    }

    public CommonCurrency currency() {
        return this.currency;
    }

    public CommonVat vat() {
        return this.vat;
    }

    public DeliveryOptionCalculationMode calculationMode() {
        return this.calculationMode;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderDeliveryCostDelivery)) {
            return false;
        }
        OrderDeliveryCostDelivery other = (OrderDeliveryCostDelivery) obj;
        return java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.merchantOrderIds, other.merchantOrderIds)
                && java.util.Objects.equals(this.deliveryType, other.deliveryType)
                && java.util.Objects.equals(this.price, other.price)
                && java.util.Objects.equals(this.currency, other.currency)
                && java.util.Objects.equals(this.vat, other.vat)
                && java.util.Objects.equals(this.calculationMode, other.calculationMode);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.clientOrderId, this.merchantOrderIds, this.deliveryType,
                this.price, this.currency, this.vat, this.calculationMode);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderDeliveryCostDelivery[")
                .append("clientOrderId=").append(this.clientOrderId)
                .append(", merchantOrderIds=").append(this.merchantOrderIds)
                .append(", deliveryType=").append(this.deliveryType)
                .append(", price=").append(this.price)
                .append(", currency=").append(this.currency)
                .append(", vat=").append(this.vat)
                .append(", calculationMode=").append(this.calculationMode)
                .append(']').toString();
    }

    public void validate() {
        if (price == null) {
            throw new IllegalArgumentException("OrderDeliveryCostDelivery.price is required");
        }

        if (currency == null) {
            throw new IllegalArgumentException("OrderDeliveryCostDelivery.currency is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String clientOrderId;
        private List<String> merchantOrderIds;
        private DeliveryType deliveryType;
        private Long price;
        private CommonCurrency currency;
        private CommonVat vat;
        private DeliveryOptionCalculationMode calculationMode;

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder merchantOrderIds(List<String> value) {
            this.merchantOrderIds = value;
            return this;
        }

        public Builder deliveryType(DeliveryType value) {
            this.deliveryType = value;
            return this;
        }

        public Builder price(Long value) {
            this.price = value;
            return this;
        }

        public Builder currency(CommonCurrency value) {
            this.currency = value;
            return this;
        }

        public Builder vat(CommonVat value) {
            this.vat = value;
            return this;
        }

        public Builder calculationMode(DeliveryOptionCalculationMode value) {
            this.calculationMode = value;
            return this;
        }

        public OrderDeliveryCostDelivery build() {
            return new OrderDeliveryCostDelivery(clientOrderId, merchantOrderIds, deliveryType, price,
                    currency, vat, calculationMode);
        }
    }
}
