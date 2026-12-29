package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionSetResultsProductCardUnionResultsRequest {

    @JsonProperty("filter")
    private final ProductCardUnionSetResultsProductCardUnionResultsRequestFilter filter;
    @JsonProperty("pagination")
    private final ProductCardUnionSetResultsPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionSetResultsProductCardUnionResultsRequest(
            @JsonProperty("filter") ProductCardUnionSetResultsProductCardUnionResultsRequestFilter filter,
            @JsonProperty("pagination") ProductCardUnionSetResultsPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public ProductCardUnionSetResultsProductCardUnionResultsRequestFilter filter() {
        return this.filter;
    }

    public ProductCardUnionSetResultsPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardUnionSetResultsProductCardUnionResultsRequest)) {
            return false;
        }
        ProductCardUnionSetResultsProductCardUnionResultsRequest other = (ProductCardUnionSetResultsProductCardUnionResultsRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionSetResultsProductCardUnionResultsRequest[")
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

        private ProductCardUnionSetResultsProductCardUnionResultsRequestFilter filter;
        private ProductCardUnionSetResultsPagination pagination;

        public Builder filter(ProductCardUnionSetResultsProductCardUnionResultsRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(ProductCardUnionSetResultsPagination value) {
            this.pagination = value;
            return this;
        }

        public ProductCardUnionSetResultsProductCardUnionResultsRequest build() {
            return new ProductCardUnionSetResultsProductCardUnionResultsRequest(filter, pagination);
        }
    }
}
