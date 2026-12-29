package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionDeleteResultsProductCardUnionResultsResponse {

    @JsonProperty("results")
    private final List<ProductCardUnionDeleteResultsProductCardUnionResult> results;
    @JsonProperty("pagination")
    private final ProductCardUnionDeleteResultsPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionDeleteResultsProductCardUnionResultsResponse(
            @JsonProperty("results") List<ProductCardUnionDeleteResultsProductCardUnionResult> results,
            @JsonProperty("pagination") ProductCardUnionDeleteResultsPaginationResult pagination) {
        this.results = results;
        this.pagination = pagination;
    }

    public List<ProductCardUnionDeleteResultsProductCardUnionResult> results() {
        return this.results;
    }

    public ProductCardUnionDeleteResultsPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardUnionDeleteResultsProductCardUnionResultsResponse)) {
            return false;
        }
        ProductCardUnionDeleteResultsProductCardUnionResultsResponse other = (ProductCardUnionDeleteResultsProductCardUnionResultsResponse) obj;
        return java.util.Objects.equals(this.results, other.results)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.results, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionDeleteResultsProductCardUnionResultsResponse[")
                .append("results=").append(this.results)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (results == null) {
            throw new IllegalArgumentException(
                    "ProductCardUnionDeleteResultsProductCardUnionResultsResponse.results is required");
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
                    "ProductCardUnionDeleteResultsProductCardUnionResultsResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ProductCardUnionDeleteResultsProductCardUnionResult> results;
        private ProductCardUnionDeleteResultsPaginationResult pagination;

        public Builder results(List<ProductCardUnionDeleteResultsProductCardUnionResult> value) {
            this.results = value;
            return this;
        }

        public Builder pagination(ProductCardUnionDeleteResultsPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public ProductCardUnionDeleteResultsProductCardUnionResultsResponse build() {
            return new ProductCardUnionDeleteResultsProductCardUnionResultsResponse(results, pagination);
        }
    }
}
