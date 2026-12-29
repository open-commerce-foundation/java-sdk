package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardBlockReasonsRequestFilter {

    @JsonProperty("seller_sku_id")
    private final String sellerSkuId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardBlockReasonsRequestFilter(@JsonProperty("seller_sku_id") String sellerSkuId) {
        this.sellerSkuId = sellerSkuId;
    }

    public String sellerSkuId() {
        return this.sellerSkuId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardBlockReasonsRequestFilter)) {
            return false;
        }
        ProductCardBlockReasonsRequestFilter other = (ProductCardBlockReasonsRequestFilter) obj;
        return java.util.Objects.equals(this.sellerSkuId, other.sellerSkuId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.sellerSkuId);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardBlockReasonsRequestFilter[")
                .append("sellerSkuId=").append(this.sellerSkuId)
                .append(']').toString();
    }

    public void validate() {
        if (sellerSkuId == null) {
            throw new IllegalArgumentException(
                    "ProductCardBlockReasonsRequestFilter.sellerSkuId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String sellerSkuId;

        public Builder sellerSkuId(String value) {
            this.sellerSkuId = value;
            return this;
        }

        public ProductCardBlockReasonsRequestFilter build() {
            return new ProductCardBlockReasonsRequestFilter(sellerSkuId);
        }
    }
}
