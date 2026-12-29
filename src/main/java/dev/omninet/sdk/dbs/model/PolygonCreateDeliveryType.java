package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonCreateDeliveryType {

    @JsonProperty("delivery_type")
    private final LocationDeliveryType deliveryType;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonCreateDeliveryType(@JsonProperty("delivery_type") LocationDeliveryType deliveryType) {
        this.deliveryType = deliveryType;
    }

    public LocationDeliveryType deliveryType() {
        return this.deliveryType;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonCreateDeliveryType)) {
            return false;
        }
        PolygonCreateDeliveryType other = (PolygonCreateDeliveryType) obj;
        return java.util.Objects.equals(this.deliveryType, other.deliveryType);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.deliveryType);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonCreateDeliveryType[")
                .append("deliveryType=").append(this.deliveryType)
                .append(']').toString();
    }

    public void validate() {
        if (deliveryType == null) {
            throw new IllegalArgumentException("PolygonCreateDeliveryType.deliveryType is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private LocationDeliveryType deliveryType;

        public Builder deliveryType(LocationDeliveryType value) {
            this.deliveryType = value;
            return this;
        }

        public PolygonCreateDeliveryType build() {
            return new PolygonCreateDeliveryType(deliveryType);
        }
    }
}
