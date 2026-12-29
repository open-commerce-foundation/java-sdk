package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class Delivery {

    @JsonProperty("delivery_type")
    private final DeliveryType deliveryType;
    @JsonProperty("address_tail")
    private final String addressTail;
    @JsonProperty("comment")
    private final String comment;
    @JsonProperty("latitude")
    private final BigDecimal latitude;
    @JsonProperty("provider_location_id")
    private final String providerLocationId;
    @JsonProperty("longitude")
    private final BigDecimal longitude;
    @JsonProperty("courier")
    private final OrdersFbsCourier courier;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public Delivery(@JsonProperty("delivery_type") DeliveryType deliveryType,
            @JsonProperty("address_tail") String addressTail,
            @JsonProperty("comment") String comment,
            @JsonProperty("latitude") BigDecimal latitude,
            @JsonProperty("provider_location_id") String providerLocationId,
            @JsonProperty("longitude") BigDecimal longitude,
            @JsonProperty("courier") OrdersFbsCourier courier) {
        this.deliveryType = deliveryType;
        this.addressTail = addressTail;
        this.comment = comment;
        this.latitude = latitude;
        this.providerLocationId = providerLocationId;
        this.longitude = longitude;
        this.courier = courier;
    }

    public DeliveryType deliveryType() {
        return this.deliveryType;
    }

    public String addressTail() {
        return this.addressTail;
    }

    public String comment() {
        return this.comment;
    }

    public BigDecimal latitude() {
        return this.latitude;
    }

    public String providerLocationId() {
        return this.providerLocationId;
    }

    public BigDecimal longitude() {
        return this.longitude;
    }

    public OrdersFbsCourier courier() {
        return this.courier;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Delivery)) {
            return false;
        }
        Delivery other = (Delivery) obj;
        return java.util.Objects.equals(this.deliveryType, other.deliveryType)
                && java.util.Objects.equals(this.addressTail, other.addressTail)
                && java.util.Objects.equals(this.comment, other.comment)
                && java.util.Objects.equals(this.latitude, other.latitude)
                && java.util.Objects.equals(this.providerLocationId, other.providerLocationId)
                && java.util.Objects.equals(this.longitude, other.longitude)
                && java.util.Objects.equals(this.courier, other.courier);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.deliveryType, this.addressTail, this.comment, this.latitude,
                this.providerLocationId, this.longitude, this.courier);
    }

    @Override
    public String toString() {
        return new StringBuilder("Delivery[")
                .append("deliveryType=").append(this.deliveryType)
                .append(", addressTail=").append(this.addressTail)
                .append(", comment=").append(this.comment)
                .append(", latitude=").append(this.latitude)
                .append(", providerLocationId=").append(this.providerLocationId)
                .append(", longitude=").append(this.longitude)
                .append(", courier=").append(this.courier)
                .append(']').toString();
    }

    public void validate() {
        if (deliveryType == null) {
            throw new IllegalArgumentException("Delivery.deliveryType is required");
        }

        if (courier != null) {
            courier.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private DeliveryType deliveryType;
        private String addressTail;
        private String comment;
        private BigDecimal latitude;
        private String providerLocationId;
        private BigDecimal longitude;
        private OrdersFbsCourier courier;

        public Builder deliveryType(DeliveryType value) {
            this.deliveryType = value;
            return this;
        }

        public Builder addressTail(String value) {
            this.addressTail = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public Builder latitude(BigDecimal value) {
            this.latitude = value;
            return this;
        }

        public Builder providerLocationId(String value) {
            this.providerLocationId = value;
            return this;
        }

        public Builder longitude(BigDecimal value) {
            this.longitude = value;
            return this;
        }

        public Builder courier(OrdersFbsCourier value) {
            this.courier = value;
            return this;
        }

        public Delivery build() {
            return new Delivery(deliveryType, addressTail, comment, latitude, providerLocationId, longitude,
                    courier);
        }
    }
}
