package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionSetResultsProductCardUnionResultsResponse {

    @JsonProperty("results")
    private final List<ProductCardUnionSetResultsProductCardUnionResult> results;
    @JsonProperty("pagination")
    private final ProductCardUnionSetResultsPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionSetResultsProductCardUnionResultsResponse(
            @JsonProperty("results") List<ProductCardUnionSetResultsProductCardUnionResult> results,
            @JsonProperty("pagination") ProductCardUnionSetResultsPaginationResult pagination) {
        this.results = results;
        this.pagination = pagination;
    }

    public List<ProductCardUnionSetResultsProductCardUnionResult> results() {
        return this.results;
    }

    public ProductCardUnionSetResultsPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardUnionSetResultsProductCardUnionResultsResponse)) {
            return false;
        }
        ProductCardUnionSetResultsProductCardUnionResultsResponse other = (ProductCardUnionSetResultsProductCardUnionResultsResponse) obj;
        return java.util.Objects.equals(this.results, other.results)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.results, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionSetResultsProductCardUnionResultsResponse[")
                .append("results=").append(this.results)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (results == null) {
            throw new IllegalArgumentException(
                    "ProductCardUnionSetResultsProductCardUnionResultsResponse.results is required");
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
                    "ProductCardUnionSetResultsProductCardUnionResultsResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ProductCardUnionSetResultsProductCardUnionResult> results;
        private ProductCardUnionSetResultsPaginationResult pagination;

        public Builder results(List<ProductCardUnionSetResultsProductCardUnionResult> value) {
            this.results = value;
            return this;
        }

        public Builder pagination(ProductCardUnionSetResultsPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public ProductCardUnionSetResultsProductCardUnionResultsResponse build() {
            return new ProductCardUnionSetResultsProductCardUnionResultsResponse(results, pagination);
        }
    }
}
