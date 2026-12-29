package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardSaleManageProductCardSaleRequestItemsItem {

    @JsonProperty("seller_sku_id")
    private final String sellerSkuId;
    @JsonProperty("on_sale")
    private final Boolean onSale;
    @JsonProperty("reason")
    private final String reason;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardSaleManageProductCardSaleRequestItemsItem(
            @JsonProperty("seller_sku_id") String sellerSkuId,
            @JsonProperty("on_sale") Boolean onSale,
            @JsonProperty("reason") String reason) {
        this.sellerSkuId = sellerSkuId;
        this.onSale = onSale;
        this.reason = reason;
    }

    public String sellerSkuId() {
        return this.sellerSkuId;
    }

    public Boolean onSale() {
        return this.onSale;
    }

    public String reason() {
        return this.reason;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardSaleManageProductCardSaleRequestItemsItem)) {
            return false;
        }
        ProductCardSaleManageProductCardSaleRequestItemsItem other = (ProductCardSaleManageProductCardSaleRequestItemsItem) obj;
        return java.util.Objects.equals(this.sellerSkuId, other.sellerSkuId)
                && java.util.Objects.equals(this.onSale, other.onSale)
                && java.util.Objects.equals(this.reason, other.reason);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.sellerSkuId, this.onSale, this.reason);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardSaleManageProductCardSaleRequestItemsItem[")
                .append("sellerSkuId=").append(this.sellerSkuId)
                .append(", onSale=").append(this.onSale)
                .append(", reason=").append(this.reason)
                .append(']').toString();
    }

    public void validate() {
        if (sellerSkuId == null) {
            throw new IllegalArgumentException(
                    "ProductCardSaleManageProductCardSaleRequestItemsItem.sellerSkuId is required");
        }

        if (onSale == null) {
            throw new IllegalArgumentException(
                    "ProductCardSaleManageProductCardSaleRequestItemsItem.onSale is required");
        }

        if (reason == null) {
            throw new IllegalArgumentException(
                    "ProductCardSaleManageProductCardSaleRequestItemsItem.reason is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String sellerSkuId;
        private Boolean onSale;
        private String reason;

        public Builder sellerSkuId(String value) {
            this.sellerSkuId = value;
            return this;
        }

        public Builder onSale(Boolean value) {
            this.onSale = value;
            return this;
        }

        public Builder reason(String value) {
            this.reason = value;
            return this;
        }

        public ProductCardSaleManageProductCardSaleRequestItemsItem build() {
            return new ProductCardSaleManageProductCardSaleRequestItemsItem(sellerSkuId, onSale, reason);
        }
    }
}
