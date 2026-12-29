package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonDeliveryOptionsCalculateItem {

    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonDeliveryOptionsCalculateItem(@JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId) {
        this.productId = productId;
        this.offerId = offerId;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonDeliveryOptionsCalculateItem)) {
            return false;
        }
        PolygonDeliveryOptionsCalculateItem other = (PolygonDeliveryOptionsCalculateItem) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonDeliveryOptionsCalculateItem[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String productId;
        private String offerId;

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public PolygonDeliveryOptionsCalculateItem build() {
            return new PolygonDeliveryOptionsCalculateItem(productId, offerId);
        }
    }
}
