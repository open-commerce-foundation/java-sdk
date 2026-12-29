package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboItem {

    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "barcode")
    private final String barcode;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "market_barcode")
    private final String marketBarcode;
    @JsonProperty("quantity")
    private final Integer quantity;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "packed_quantity")
    private final Integer packedQuantity;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboItem(@JsonProperty("offer_id") String offerId,
            @JsonProperty("product_id") String productId,
            @JsonProperty("barcode") String barcode,
            @JsonProperty("market_barcode") String marketBarcode,
            @JsonProperty("quantity") Integer quantity,
            @JsonProperty("packed_quantity") Integer packedQuantity) {
        this.offerId = offerId;
        this.productId = productId;
        this.barcode = barcode;
        this.marketBarcode = marketBarcode;
        this.quantity = quantity;
        this.packedQuantity = packedQuantity;
    }

    public String offerId() {
        return this.offerId;
    }

    public String productId() {
        return this.productId;
    }

    public String barcode() {
        return this.barcode;
    }

    public String marketBarcode() {
        return this.marketBarcode;
    }

    public Integer quantity() {
        return this.quantity;
    }

    public Integer packedQuantity() {
        return this.packedQuantity;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboItem)) {
            return false;
        }
        ShipmentFboItem other = (ShipmentFboItem) obj;
        return java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.barcode, other.barcode)
                && java.util.Objects.equals(this.marketBarcode, other.marketBarcode)
                && java.util.Objects.equals(this.quantity, other.quantity)
                && java.util.Objects.equals(this.packedQuantity, other.packedQuantity);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.offerId, this.productId, this.barcode, this.marketBarcode,
                this.quantity, this.packedQuantity);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboItem[")
                .append("offerId=").append(this.offerId)
                .append(", productId=").append(this.productId)
                .append(", barcode=").append(this.barcode)
                .append(", marketBarcode=").append(this.marketBarcode)
                .append(", quantity=").append(this.quantity)
                .append(", packedQuantity=").append(this.packedQuantity)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");

    public void validate() {
        if (offerId == null) {
            throw new IllegalArgumentException("ShipmentFboItem.offerId is required");
        }

        if (productId == null) {
            throw new IllegalArgumentException("ShipmentFboItem.productId is required");
        }

        if (quantity == null) {
            throw new IllegalArgumentException("ShipmentFboItem.quantity is required");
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
        private String barcode;
        private String marketBarcode;
        private Integer quantity;
        private Integer packedQuantity;

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder barcode(String value) {
            this.barcode = value;
            return this;
        }

        public Builder marketBarcode(String value) {
            this.marketBarcode = value;
            return this;
        }

        public Builder quantity(Integer value) {
            this.quantity = value;
            return this;
        }

        public Builder packedQuantity(Integer value) {
            this.packedQuantity = value;
            return this;
        }

        public ShipmentFboItem build() {
            return new ShipmentFboItem(offerId, productId, barcode, marketBarcode, quantity, packedQuantity);
        }
    }
}
