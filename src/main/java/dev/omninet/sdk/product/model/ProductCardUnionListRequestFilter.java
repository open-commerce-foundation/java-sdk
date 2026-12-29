package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionListRequestFilter {

    @JsonProperty("seller_spu_ids")
    private final List<String> sellerSpuIds;
    @JsonProperty("seller_sku_ids")
    private final List<String> sellerSkuIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionListRequestFilter(@JsonProperty("seller_spu_ids") List<String> sellerSpuIds,
            @JsonProperty("seller_sku_ids") List<String> sellerSkuIds) {
        this.sellerSpuIds = sellerSpuIds;
        this.sellerSkuIds = sellerSkuIds;
    }

    public List<String> sellerSpuIds() {
        return this.sellerSpuIds;
    }

    public List<String> sellerSkuIds() {
        return this.sellerSkuIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardUnionListRequestFilter)) {
            return false;
        }
        ProductCardUnionListRequestFilter other = (ProductCardUnionListRequestFilter) obj;
        return java.util.Objects.equals(this.sellerSpuIds, other.sellerSpuIds)
                && java.util.Objects.equals(this.sellerSkuIds, other.sellerSkuIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.sellerSpuIds, this.sellerSkuIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionListRequestFilter[")
                .append("sellerSpuIds=").append(this.sellerSpuIds)
                .append(", sellerSkuIds=").append(this.sellerSkuIds)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> sellerSpuIds;
        private List<String> sellerSkuIds;

        public Builder sellerSpuIds(List<String> value) {
            this.sellerSpuIds = value;
            return this;
        }

        public Builder sellerSkuIds(List<String> value) {
            this.sellerSkuIds = value;
            return this;
        }

        public ProductCardUnionListRequestFilter build() {
            return new ProductCardUnionListRequestFilter(sellerSpuIds, sellerSkuIds);
        }
    }
}
