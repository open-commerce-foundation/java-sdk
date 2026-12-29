package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DeliveryFbo {

    @JsonProperty("delivery_type")
    private final DeliveryFboType deliveryType;
    @JsonProperty("region")
    private final String region;
    @JsonProperty("city")
    private final String city;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DeliveryFbo(@JsonProperty("delivery_type") DeliveryFboType deliveryType,
            @JsonProperty("region") String region,
            @JsonProperty("city") String city) {
        this.deliveryType = deliveryType;
        this.region = region;
        this.city = city;
    }

    public DeliveryFboType deliveryType() {
        return this.deliveryType;
    }

    public String region() {
        return this.region;
    }

    public String city() {
        return this.city;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeliveryFbo)) {
            return false;
        }
        DeliveryFbo other = (DeliveryFbo) obj;
        return java.util.Objects.equals(this.deliveryType, other.deliveryType)
                && java.util.Objects.equals(this.region, other.region)
                && java.util.Objects.equals(this.city, other.city);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.deliveryType, this.region, this.city);
    }

    @Override
    public String toString() {
        return new StringBuilder("DeliveryFbo[")
                .append("deliveryType=").append(this.deliveryType)
                .append(", region=").append(this.region)
                .append(", city=").append(this.city)
                .append(']').toString();
    }

    public void validate() {
        if (deliveryType == null) {
            throw new IllegalArgumentException("DeliveryFbo.deliveryType is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private DeliveryFboType deliveryType;
        private String region;
        private String city;

        public Builder deliveryType(DeliveryFboType value) {
            this.deliveryType = value;
            return this;
        }

        public Builder region(String value) {
            this.region = value;
            return this;
        }

        public Builder city(String value) {
            this.city = value;
            return this;
        }

        public DeliveryFbo build() {
            return new DeliveryFbo(deliveryType, region, city);
        }
    }
}
