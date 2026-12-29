package dev.omninet.sdk.dbs.model;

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
    @JsonProperty("longitude")
    private final BigDecimal longitude;
    @JsonProperty("provider_location_id")
    private final String providerLocationId;
    @JsonProperty("provider_id")
    private final LocationProviderId providerId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public Delivery(@JsonProperty("delivery_type") DeliveryType deliveryType,
            @JsonProperty("address_tail") String addressTail,
            @JsonProperty("comment") String comment,
            @JsonProperty("latitude") BigDecimal latitude,
            @JsonProperty("longitude") BigDecimal longitude,
            @JsonProperty("provider_location_id") String providerLocationId,
            @JsonProperty("provider_id") LocationProviderId providerId) {
        this.deliveryType = deliveryType;
        this.addressTail = addressTail;
        this.comment = comment;
        this.latitude = latitude;
        this.longitude = longitude;
        this.providerLocationId = providerLocationId;
        this.providerId = providerId;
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

    public BigDecimal longitude() {
        return this.longitude;
    }

    public String providerLocationId() {
        return this.providerLocationId;
    }

    public LocationProviderId providerId() {
        return this.providerId;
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
                && java.util.Objects.equals(this.longitude, other.longitude)
                && java.util.Objects.equals(this.providerLocationId, other.providerLocationId)
                && java.util.Objects.equals(this.providerId, other.providerId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.deliveryType, this.addressTail, this.comment, this.latitude,
                this.longitude, this.providerLocationId, this.providerId);
    }

    @Override
    public String toString() {
        return new StringBuilder("Delivery[")
                .append("deliveryType=").append(this.deliveryType)
                .append(", addressTail=").append(this.addressTail)
                .append(", comment=").append(this.comment)
                .append(", latitude=").append(this.latitude)
                .append(", longitude=").append(this.longitude)
                .append(", providerLocationId=").append(this.providerLocationId)
                .append(", providerId=").append(this.providerId)
                .append(']').toString();
    }

    public void validate() {
        if (deliveryType == null) {
            throw new IllegalArgumentException("Delivery.deliveryType is required");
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
        private BigDecimal longitude;
        private String providerLocationId;
        private LocationProviderId providerId;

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

        public Builder longitude(BigDecimal value) {
            this.longitude = value;
            return this;
        }

        public Builder providerLocationId(String value) {
            this.providerLocationId = value;
            return this;
        }

        public Builder providerId(LocationProviderId value) {
            this.providerId = value;
            return this;
        }

        public Delivery build() {
            return new Delivery(deliveryType, addressTail, comment, latitude, longitude, providerLocationId,
                    providerId);
        }
    }
}
