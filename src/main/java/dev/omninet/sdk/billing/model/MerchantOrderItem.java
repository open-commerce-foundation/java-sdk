package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class MerchantOrderItem {

    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("product_name")
    private final String productName;
    @JsonProperty("item_type")
    private final BillingOrderItemType itemType;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public MerchantOrderItem(@JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("product_name") String productName,
            @JsonProperty("item_type") BillingOrderItemType itemType) {
        this.productId = productId;
        this.offerId = offerId;
        this.productName = productName;
        this.itemType = itemType;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public String productName() {
        return this.productName;
    }

    public BillingOrderItemType itemType() {
        return this.itemType;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MerchantOrderItem)) {
            return false;
        }
        MerchantOrderItem other = (MerchantOrderItem) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.productName, other.productName)
                && java.util.Objects.equals(this.itemType, other.itemType);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.productName, this.itemType);
    }

    @Override
    public String toString() {
        return new StringBuilder("MerchantOrderItem[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", productName=").append(this.productName)
                .append(", itemType=").append(this.itemType)
                .append(']').toString();
    }

    public void validate() {
        if (productId == null) {
            throw new IllegalArgumentException("MerchantOrderItem.productId is required");
        }

        if (offerId == null) {
            throw new IllegalArgumentException("MerchantOrderItem.offerId is required");
        }

        if (productName == null) {
            throw new IllegalArgumentException("MerchantOrderItem.productName is required");
        }

        if (itemType == null) {
            throw new IllegalArgumentException("MerchantOrderItem.itemType is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String productId;
        private String offerId;
        private String productName;
        private BillingOrderItemType itemType;

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder productName(String value) {
            this.productName = value;
            return this;
        }

        public Builder itemType(BillingOrderItemType value) {
            this.itemType = value;
            return this;
        }

        public MerchantOrderItem build() {
            return new MerchantOrderItem(productId, offerId, productName, itemType);
        }
    }
}
