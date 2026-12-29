package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionSetResultsProductCardUnionResultsRequestFilter {

    @JsonProperty("union_set_proposal_ids")
    private final List<String> unionSetProposalIds;
    @JsonProperty("seller_spu_ids")
    private final List<String> sellerSpuIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionSetResultsProductCardUnionResultsRequestFilter(
            @JsonProperty("union_set_proposal_ids") List<String> unionSetProposalIds,
            @JsonProperty("seller_spu_ids") List<String> sellerSpuIds) {
        this.unionSetProposalIds = unionSetProposalIds;
        this.sellerSpuIds = sellerSpuIds;
    }

    public List<String> unionSetProposalIds() {
        return this.unionSetProposalIds;
    }

    public List<String> sellerSpuIds() {
        return this.sellerSpuIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardUnionSetResultsProductCardUnionResultsRequestFilter)) {
            return false;
        }
        ProductCardUnionSetResultsProductCardUnionResultsRequestFilter other = (ProductCardUnionSetResultsProductCardUnionResultsRequestFilter) obj;
        return java.util.Objects.equals(this.unionSetProposalIds, other.unionSetProposalIds)
                && java.util.Objects.equals(this.sellerSpuIds, other.sellerSpuIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.unionSetProposalIds, this.sellerSpuIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionSetResultsProductCardUnionResultsRequestFilter[")
                .append("unionSetProposalIds=").append(this.unionSetProposalIds)
                .append(", sellerSpuIds=").append(this.sellerSpuIds)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> unionSetProposalIds;
        private List<String> sellerSpuIds;

        public Builder unionSetProposalIds(List<String> value) {
            this.unionSetProposalIds = value;
            return this;
        }

        public Builder sellerSpuIds(List<String> value) {
            this.sellerSpuIds = value;
            return this;
        }

        public ProductCardUnionSetResultsProductCardUnionResultsRequestFilter build() {
            return new ProductCardUnionSetResultsProductCardUnionResultsRequestFilter(unionSetProposalIds,
                    sellerSpuIds);
        }
    }
}
