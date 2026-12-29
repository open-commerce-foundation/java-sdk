package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LabelFboItemsGetItem {

    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("quantity")
    private final Integer quantity;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LabelFboItemsGetItem(@JsonProperty("offer_id") String offerId,
            @JsonProperty("product_id") String productId,
            @JsonProperty("quantity") Integer quantity) {
        this.offerId = offerId;
        this.productId = productId;
        this.quantity = quantity;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabelFboItemsGetItem)) {
            return false;
        }
        LabelFboItemsGetItem other = (LabelFboItemsGetItem) obj;
        return java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.quantity, other.quantity);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.offerId, this.productId, this.quantity);
    }

    @Override
    public String toString() {
        return new StringBuilder("LabelFboItemsGetItem[")
                .append("offerId=").append(this.offerId)
                .append(", productId=").append(this.productId)
                .append(", quantity=").append(this.quantity)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");

    public void validate() {
        if (quantity == null) {
            throw new IllegalArgumentException("LabelFboItemsGetItem.quantity is required");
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

        public LabelFboItemsGetItem build() {
            return new LabelFboItemsGetItem(offerId, productId, quantity);
        }
    }
}
