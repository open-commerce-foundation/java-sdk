package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalProposalSetListRequest {

    @JsonProperty("filter")
    private final ProductCardPhysicalProposalSetListRequestFilter filter;
    @JsonProperty("pagination")
    private final ProductCardPhysicalProposalSetListPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalProposalSetListRequest(
            @JsonProperty("filter") ProductCardPhysicalProposalSetListRequestFilter filter,
            @JsonProperty("pagination") ProductCardPhysicalProposalSetListPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public ProductCardPhysicalProposalSetListRequestFilter filter() {
        return this.filter;
    }

    public ProductCardPhysicalProposalSetListPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalProposalSetListRequest)) {
            return false;
        }
        ProductCardPhysicalProposalSetListRequest other = (ProductCardPhysicalProposalSetListRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalProposalSetListRequest[")
                .append("filter=").append(this.filter)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (filter != null) {
            filter.validate();
        }

        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ProductCardPhysicalProposalSetListRequestFilter filter;
        private ProductCardPhysicalProposalSetListPagination pagination;

        public Builder filter(ProductCardPhysicalProposalSetListRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(ProductCardPhysicalProposalSetListPagination value) {
            this.pagination = value;
            return this;
        }

        public ProductCardPhysicalProposalSetListRequest build() {
            return new ProductCardPhysicalProposalSetListRequest(filter, pagination);
        }
    }
}
