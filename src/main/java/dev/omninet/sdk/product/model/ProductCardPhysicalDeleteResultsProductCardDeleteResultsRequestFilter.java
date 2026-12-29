package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter {

    @JsonProperty("card_delete_proposal_ids")
    private final List<String> cardDeleteProposalIds;
    @JsonProperty("seller_sku_ids")
    private final List<String> sellerSkuIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter(
            @JsonProperty("card_delete_proposal_ids") List<String> cardDeleteProposalIds,
            @JsonProperty("seller_sku_ids") List<String> sellerSkuIds) {
        this.cardDeleteProposalIds = cardDeleteProposalIds;
        this.sellerSkuIds = sellerSkuIds;
    }

    public List<String> cardDeleteProposalIds() {
        return this.cardDeleteProposalIds;
    }

    public List<String> sellerSkuIds() {
        return this.sellerSkuIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter)) {
            return false;
        }
        ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter other = (ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter) obj;
        return java.util.Objects.equals(this.cardDeleteProposalIds, other.cardDeleteProposalIds)
                && java.util.Objects.equals(this.sellerSkuIds, other.sellerSkuIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.cardDeleteProposalIds, this.sellerSkuIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter[")
                .append("cardDeleteProposalIds=").append(this.cardDeleteProposalIds)
                .append(", sellerSkuIds=").append(this.sellerSkuIds)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> cardDeleteProposalIds;
        private List<String> sellerSkuIds;

        public Builder cardDeleteProposalIds(List<String> value) {
            this.cardDeleteProposalIds = value;
            return this;
        }

        public Builder sellerSkuIds(List<String> value) {
            this.sellerSkuIds = value;
            return this;
        }

        public ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter build() {
            return new ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter(
                    cardDeleteProposalIds, sellerSkuIds);
        }
    }
}
