package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalProposalSetListResponse {

    @JsonProperty("results")
    private final List<ProductCardPhysicalProposalSetListProposal> results;
    @JsonProperty("pagination")
    private final ProductCardPhysicalProposalSetListPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalProposalSetListResponse(
            @JsonProperty("results") List<ProductCardPhysicalProposalSetListProposal> results,
            @JsonProperty("pagination") ProductCardPhysicalProposalSetListPaginationResult pagination) {
        this.results = results;
        this.pagination = pagination;
    }

    public List<ProductCardPhysicalProposalSetListProposal> results() {
        return this.results;
    }

    public ProductCardPhysicalProposalSetListPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalProposalSetListResponse)) {
            return false;
        }
        ProductCardPhysicalProposalSetListResponse other = (ProductCardPhysicalProposalSetListResponse) obj;
        return java.util.Objects.equals(this.results, other.results)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.results, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalProposalSetListResponse[")
                .append("results=").append(this.results)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (results == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalProposalSetListResponse.results is required");
        }
        if (results != null) {
            for (var item2 : results) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalProposalSetListResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ProductCardPhysicalProposalSetListProposal> results;
        private ProductCardPhysicalProposalSetListPaginationResult pagination;

        public Builder results(List<ProductCardPhysicalProposalSetListProposal> value) {
            this.results = value;
            return this;
        }

        public Builder pagination(ProductCardPhysicalProposalSetListPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public ProductCardPhysicalProposalSetListResponse build() {
            return new ProductCardPhysicalProposalSetListResponse(results, pagination);
        }
    }
}
