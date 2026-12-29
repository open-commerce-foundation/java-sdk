package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionDeleteResultsProductCardUnionResultsRequest {

    @JsonProperty("filter")
    private final ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter filter;
    @JsonProperty("pagination")
    private final ProductCardUnionDeleteResultsPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionDeleteResultsProductCardUnionResultsRequest(
            @JsonProperty("filter") ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter filter,
            @JsonProperty("pagination") ProductCardUnionDeleteResultsPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter filter() {
        return this.filter;
    }

    public ProductCardUnionDeleteResultsPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardUnionDeleteResultsProductCardUnionResultsRequest)) {
            return false;
        }
        ProductCardUnionDeleteResultsProductCardUnionResultsRequest other = (ProductCardUnionDeleteResultsProductCardUnionResultsRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionDeleteResultsProductCardUnionResultsRequest[")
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

        private ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter filter;
        private ProductCardUnionDeleteResultsPagination pagination;

        public Builder filter(ProductCardUnionDeleteResultsProductCardUnionResultsRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(ProductCardUnionDeleteResultsPagination value) {
            this.pagination = value;
            return this;
        }

        public ProductCardUnionDeleteResultsProductCardUnionResultsRequest build() {
            return new ProductCardUnionDeleteResultsProductCardUnionResultsRequest(filter, pagination);
        }
    }
}
