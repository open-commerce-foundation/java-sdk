package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboPackageCount {

    @JsonProperty("type")
    private final ShipmentFboPackageType type;
    @JsonProperty("quantity")
    private final Integer quantity;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboPackageCount(@JsonProperty("type") ShipmentFboPackageType type,
            @JsonProperty("quantity") Integer quantity) {
        this.type = type;
        this.quantity = quantity;
    }

    public ShipmentFboPackageType type() {
        return this.type;
    }

    public Integer quantity() {
        return this.quantity;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboPackageCount)) {
            return false;
        }
        ShipmentFboPackageCount other = (ShipmentFboPackageCount) obj;
        return java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.quantity, other.quantity);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.type, this.quantity);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboPackageCount[")
                .append("type=").append(this.type)
                .append(", quantity=").append(this.quantity)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");

    public void validate() {
        if (type == null) {
            throw new IllegalArgumentException("ShipmentFboPackageCount.type is required");
        }

        if (quantity == null) {
            throw new IllegalArgumentException("ShipmentFboPackageCount.quantity is required");
        }
        if (quantity != null && BigDecimal.valueOf(quantity.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("quantity minimum 1");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ShipmentFboPackageType type;
        private Integer quantity;

        public Builder type(ShipmentFboPackageType value) {
            this.type = value;
            return this;
        }

        public Builder quantity(Integer value) {
            this.quantity = value;
            return this;
        }

        public ShipmentFboPackageCount build() {
            return new ShipmentFboPackageCount(type, quantity);
        }
    }
}
