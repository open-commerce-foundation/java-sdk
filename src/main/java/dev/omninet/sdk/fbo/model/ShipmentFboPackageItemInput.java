package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboPackageItemInput {

    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("quantity")
    private final Integer quantity;
    @JsonProperty("expiration_date")
    private final String expirationDate;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboPackageItemInput(@JsonProperty("offer_id") String offerId,
            @JsonProperty("product_id") String productId,
            @JsonProperty("quantity") Integer quantity,
            @JsonProperty("expiration_date") String expirationDate) {
        this.offerId = offerId;
        this.productId = productId;
        this.quantity = quantity;
        this.expirationDate = expirationDate;
    }

    public String offerId() {
        return this.offerId;
    }

    public String productId() {
        return this.productId;
    }

    public Integer quantity() {
        return this.quantity;
    }

    public String expirationDate() {
        return this.expirationDate;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboPackageItemInput)) {
            return false;
        }
        ShipmentFboPackageItemInput other = (ShipmentFboPackageItemInput) obj;
        return java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.quantity, other.quantity)
                && java.util.Objects.equals(this.expirationDate, other.expirationDate);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.offerId, this.productId, this.quantity, this.expirationDate);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboPackageItemInput[")
                .append("offerId=").append(this.offerId)
                .append(", productId=").append(this.productId)
                .append(", quantity=").append(this.quantity)
                .append(", expirationDate=").append(this.expirationDate)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");

    public void validate() {
        if (quantity == null) {
            throw new IllegalArgumentException("ShipmentFboPackageItemInput.quantity is required");
        }
        if (quantity != null && BigDecimal.valueOf(quantity.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("quantity minimum 1");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String offerId;
        private String productId;
        private Integer quantity;
        private String expirationDate;

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder quantity(Integer value) {
            this.quantity = value;
            return this;
        }

        public Builder expirationDate(String value) {
            this.expirationDate = value;
            return this;
        }

        public ShipmentFboPackageItemInput build() {
            return new ShipmentFboPackageItemInput(offerId, productId, quantity, expirationDate);
        }
    }
}
