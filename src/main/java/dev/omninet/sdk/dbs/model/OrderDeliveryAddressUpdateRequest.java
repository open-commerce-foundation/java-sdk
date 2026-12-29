package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderDeliveryAddressUpdateRequest {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("delivery")
    private final Delivery delivery;
    @JsonProperty("city")
    private final String city;
    @JsonProperty("postal_code")
    private final String postalCode;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderDeliveryAddressUpdateRequest(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("delivery") Delivery delivery,
            @JsonProperty("city") String city,
            @JsonProperty("postal_code") String postalCode) {
        this.merchantOrderId = merchantOrderId;
        this.delivery = delivery;
        this.city = city;
        this.postalCode = postalCode;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public Delivery delivery() {
        return this.delivery;
    }

    public String city() {
        return this.city;
    }

    public String postalCode() {
        return this.postalCode;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderDeliveryAddressUpdateRequest)) {
            return false;
        }
        OrderDeliveryAddressUpdateRequest other = (OrderDeliveryAddressUpdateRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.delivery, other.delivery)
                && java.util.Objects.equals(this.city, other.city)
                && java.util.Objects.equals(this.postalCode, other.postalCode);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.delivery, this.city, this.postalCode);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderDeliveryAddressUpdateRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", delivery=").append(this.delivery)
                .append(", city=").append(this.city)
                .append(", postalCode=").append(this.postalCode)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException(
                    "OrderDeliveryAddressUpdateRequest.merchantOrderId is required");
        }

        if (delivery != null) {
            delivery.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private Delivery delivery;
        private String city;
        private String postalCode;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder delivery(Delivery value) {
            this.delivery = value;
            return this;
        }

        public Builder city(String value) {
            this.city = value;
            return this;
        }

        public Builder postalCode(String value) {
            this.postalCode = value;
            return this;
        }

        public OrderDeliveryAddressUpdateRequest build() {
            return new OrderDeliveryAddressUpdateRequest(merchantOrderId, delivery, city, postalCode);
        }
    }
}
