package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderOrderUpdateRequest {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("merchant_location_id")
    private final String merchantLocationId;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("customer")
    private final CrossBorderCustomer customer;
    @JsonProperty("prices")
    private final List<CrossBorderOrderPrice> prices;
    @JsonProperty("exemplars")
    private final List<CrossBorderOrderExemplar> exemplars;
    @JsonProperty("delivery")
    private final CrossBorderOrderDelivery delivery;
    @JsonProperty("sender")
    private final CrossBorderSender sender;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderOrderUpdateRequest(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("merchant_location_id") String merchantLocationId,
            @JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("name") String name,
            @JsonProperty("customer") CrossBorderCustomer customer,
            @JsonProperty("prices") List<CrossBorderOrderPrice> prices,
            @JsonProperty("exemplars") List<CrossBorderOrderExemplar> exemplars,
            @JsonProperty("delivery") CrossBorderOrderDelivery delivery,
            @JsonProperty("sender") CrossBorderSender sender) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.merchantLocationId = merchantLocationId;
        this.productId = productId;
        this.offerId = offerId;
        this.name = name;
        this.customer = customer;
        this.prices = prices;
        this.exemplars = exemplars;
        this.delivery = delivery;
        this.sender = sender;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public String merchantLocationId() {
        return this.merchantLocationId;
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

    public CrossBorderCustomer customer() {
        return this.customer;
    }

    public List<CrossBorderOrderPrice> prices() {
        return this.prices;
    }

    public List<CrossBorderOrderExemplar> exemplars() {
        return this.exemplars;
    }

    public CrossBorderOrderDelivery delivery() {
        return this.delivery;
    }

    public CrossBorderSender sender() {
        return this.sender;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderOrderUpdateRequest)) {
            return false;
        }
        CrossBorderOrderUpdateRequest other = (CrossBorderOrderUpdateRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.merchantLocationId, other.merchantLocationId)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.customer, other.customer)
                && java.util.Objects.equals(this.prices, other.prices)
                && java.util.Objects.equals(this.exemplars, other.exemplars)
                && java.util.Objects.equals(this.delivery, other.delivery)
                && java.util.Objects.equals(this.sender, other.sender);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.merchantLocationId,
                this.productId, this.offerId, this.name, this.customer, this.prices, this.exemplars,
                this.delivery, this.sender);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderOrderUpdateRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", merchantLocationId=").append(this.merchantLocationId)
                .append(", productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", name=").append(this.name)
                .append(", customer=").append(this.customer)
                .append(", prices=").append(this.prices)
                .append(", exemplars=").append(this.exemplars)
                .append(", delivery=").append(this.delivery)
                .append(", sender=").append(this.sender)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("CrossBorderOrderUpdateRequest.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("CrossBorderOrderUpdateRequest.clientOrderId is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("CrossBorderOrderUpdateRequest.name is required");
        }

        if (customer == null) {
            throw new IllegalArgumentException("CrossBorderOrderUpdateRequest.customer is required");
        }
        if (customer != null) {
            customer.validate();
        }

        if (prices == null) {
            throw new IllegalArgumentException("CrossBorderOrderUpdateRequest.prices is required");
        }
        if (prices != null && prices.size() < 4) {
            throw new IllegalArgumentException("prices minItems 4");
        }
        if (prices != null) {
            for (var item2 : prices) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (exemplars == null) {
            throw new IllegalArgumentException("CrossBorderOrderUpdateRequest.exemplars is required");
        }
        if (exemplars != null && exemplars.size() < 1) {
            throw new IllegalArgumentException("exemplars minItems 1");
        }
        if (exemplars != null) {
            for (var item2 : exemplars) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (delivery == null) {
            throw new IllegalArgumentException("CrossBorderOrderUpdateRequest.delivery is required");
        }
        if (delivery != null) {
            delivery.validate();
        }

        if (sender == null) {
            throw new IllegalArgumentException("CrossBorderOrderUpdateRequest.sender is required");
        }
        if (sender != null) {
            sender.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String clientOrderId;
        private String merchantLocationId;
        private String productId;
        private String offerId;
        private String name;
        private CrossBorderCustomer customer;
        private List<CrossBorderOrderPrice> prices;
        private List<CrossBorderOrderExemplar> exemplars;
        private CrossBorderOrderDelivery delivery;
        private CrossBorderSender sender;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder merchantLocationId(String value) {
            this.merchantLocationId = value;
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

        public Builder customer(CrossBorderCustomer value) {
            this.customer = value;
            return this;
        }

        public Builder prices(List<CrossBorderOrderPrice> value) {
            this.prices = value;
            return this;
        }

        public Builder exemplars(List<CrossBorderOrderExemplar> value) {
            this.exemplars = value;
            return this;
        }

        public Builder delivery(CrossBorderOrderDelivery value) {
            this.delivery = value;
            return this;
        }

        public Builder sender(CrossBorderSender value) {
            this.sender = value;
            return this;
        }

        public CrossBorderOrderUpdateRequest build() {
            return new CrossBorderOrderUpdateRequest(merchantOrderId, clientOrderId, merchantLocationId,
                    productId, offerId, name, customer, prices, exemplars, delivery, sender);
        }
    }
}
