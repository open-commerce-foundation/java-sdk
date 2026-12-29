package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardSaleManageResultsRequestFilter {

    @JsonProperty("sale_set_proposal_ids")
    private final List<String> saleSetProposalIds;
    @JsonProperty("seller_sku_ids")
    private final List<String> sellerSkuIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardSaleManageResultsRequestFilter(
            @JsonProperty("sale_set_proposal_ids") List<String> saleSetProposalIds,
            @JsonProperty("seller_sku_ids") List<String> sellerSkuIds) {
        this.saleSetProposalIds = saleSetProposalIds;
        this.sellerSkuIds = sellerSkuIds;
    }

    public List<String> saleSetProposalIds() {
        return this.saleSetProposalIds;
    }

    public List<String> sellerSkuIds() {
        return this.sellerSkuIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardSaleManageResultsRequestFilter)) {
            return false;
        }
        ProductCardSaleManageResultsRequestFilter other = (ProductCardSaleManageResultsRequestFilter) obj;
        return java.util.Objects.equals(this.saleSetProposalIds, other.saleSetProposalIds)
                && java.util.Objects.equals(this.sellerSkuIds, other.sellerSkuIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.saleSetProposalIds, this.sellerSkuIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardSaleManageResultsRequestFilter[")
                .append("saleSetProposalIds=").append(this.saleSetProposalIds)
                .append(", sellerSkuIds=").append(this.sellerSkuIds)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> saleSetProposalIds;
        private List<String> sellerSkuIds;

        public Builder saleSetProposalIds(List<String> value) {
            this.saleSetProposalIds = value;
            return this;
        }

        public Builder sellerSkuIds(List<String> value) {
            this.sellerSkuIds = value;
            return this;
        }

        public ProductCardSaleManageResultsRequestFilter build() {
            return new ProductCardSaleManageResultsRequestFilter(saleSetProposalIds, sellerSkuIds);
        }
    }
}
