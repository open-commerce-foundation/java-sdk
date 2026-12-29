package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter {

    @JsonProperty("union_delete_proposal_ids")
    private final List<String> unionDeleteProposalIds;
    @JsonProperty("seller_spu_ids")
    private final List<String> sellerSpuIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter(
            @JsonProperty("union_delete_proposal_ids") List<String> unionDeleteProposalIds,
            @JsonProperty("seller_spu_ids") List<String> sellerSpuIds) {
        this.unionDeleteProposalIds = unionDeleteProposalIds;
        this.sellerSpuIds = sellerSpuIds;
    }

    public List<String> unionDeleteProposalIds() {
        return this.unionDeleteProposalIds;
    }

    public List<String> sellerSpuIds() {
        return this.sellerSpuIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter)) {
            return false;
        }
        ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter other = (ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter) obj;
        return java.util.Objects.equals(this.unionDeleteProposalIds, other.unionDeleteProposalIds)
                && java.util.Objects.equals(this.sellerSpuIds, other.sellerSpuIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.unionDeleteProposalIds, this.sellerSpuIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter[")
                .append("unionDeleteProposalIds=").append(this.unionDeleteProposalIds)
                .append(", sellerSpuIds=").append(this.sellerSpuIds)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> unionDeleteProposalIds;
        private List<String> sellerSpuIds;

        public Builder unionDeleteProposalIds(List<String> value) {
            this.unionDeleteProposalIds = value;
            return this;
        }

        public Builder sellerSpuIds(List<String> value) {
            this.sellerSpuIds = value;
            return this;
        }

        public ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter build() {
            return new ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter(
                    unionDeleteProposalIds, sellerSpuIds);
        }
    }
}
