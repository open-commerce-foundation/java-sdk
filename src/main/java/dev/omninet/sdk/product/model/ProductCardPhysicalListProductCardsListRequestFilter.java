package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListProductCardsListRequestFilter {

    @JsonProperty("product_card_status")
    private final ProductCardPhysicalListCardStatus productCardStatus;
    @JsonProperty("showcase_sku_ids")
    private final List<String> showcaseSkuIds;
    @JsonProperty("seller_sku_ids")
    private final List<String> sellerSkuIds;
    @JsonProperty("category_id")
    private final String categoryId;
    @JsonProperty("brand_id")
    private final String brandId;
    @JsonProperty("on_sale")
    private final Boolean onSale;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListProductCardsListRequestFilter(
            @JsonProperty("product_card_status") ProductCardPhysicalListCardStatus productCardStatus,
            @JsonProperty("showcase_sku_ids") List<String> showcaseSkuIds,
            @JsonProperty("seller_sku_ids") List<String> sellerSkuIds,
            @JsonProperty("category_id") String categoryId,
            @JsonProperty("brand_id") String brandId,
            @JsonProperty("on_sale") Boolean onSale) {
        this.productCardStatus = productCardStatus;
        this.showcaseSkuIds = showcaseSkuIds;
        this.sellerSkuIds = sellerSkuIds;
        this.categoryId = categoryId;
        this.brandId = brandId;
        this.onSale = onSale;
    }

    public ProductCardPhysicalListCardStatus productCardStatus() {
        return this.productCardStatus;
    }

    public List<String> showcaseSkuIds() {
        return this.showcaseSkuIds;
    }

    public List<String> sellerSkuIds() {
        return this.sellerSkuIds;
    }

    public String categoryId() {
        return this.categoryId;
    }

    public String brandId() {
        return this.brandId;
    }

    public Boolean onSale() {
        return this.onSale;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalListProductCardsListRequestFilter)) {
            return false;
        }
        ProductCardPhysicalListProductCardsListRequestFilter other = (ProductCardPhysicalListProductCardsListRequestFilter) obj;
        return java.util.Objects.equals(this.productCardStatus, other.productCardStatus)
                && java.util.Objects.equals(this.showcaseSkuIds, other.showcaseSkuIds)
                && java.util.Objects.equals(this.sellerSkuIds, other.sellerSkuIds)
                && java.util.Objects.equals(this.categoryId, other.categoryId)
                && java.util.Objects.equals(this.brandId, other.brandId)
                && java.util.Objects.equals(this.onSale, other.onSale);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productCardStatus, this.showcaseSkuIds, this.sellerSkuIds,
                this.categoryId, this.brandId, this.onSale);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalListProductCardsListRequestFilter[")
                .append("productCardStatus=").append(this.productCardStatus)
                .append(", showcaseSkuIds=").append(this.showcaseSkuIds)
                .append(", sellerSkuIds=").append(this.sellerSkuIds)
                .append(", categoryId=").append(this.categoryId)
                .append(", brandId=").append(this.brandId)
                .append(", onSale=").append(this.onSale)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ProductCardPhysicalListCardStatus productCardStatus;
        private List<String> showcaseSkuIds;
        private List<String> sellerSkuIds;
        private String categoryId;
        private String brandId;
        private Boolean onSale;

        public Builder productCardStatus(ProductCardPhysicalListCardStatus value) {
            this.productCardStatus = value;
            return this;
        }

        public Builder showcaseSkuIds(List<String> value) {
            this.showcaseSkuIds = value;
            return this;
        }

        public Builder sellerSkuIds(List<String> value) {
            this.sellerSkuIds = value;
            return this;
        }

        public Builder categoryId(String value) {
            this.categoryId = value;
            return this;
        }

        public Builder brandId(String value) {
            this.brandId = value;
            return this;
        }

        public Builder onSale(Boolean value) {
            this.onSale = value;
            return this;
        }

        public ProductCardPhysicalListProductCardsListRequestFilter build() {
            return new ProductCardPhysicalListProductCardsListRequestFilter(productCardStatus, showcaseSkuIds,
                    sellerSkuIds, categoryId, brandId, onSale);
        }
    }
}
