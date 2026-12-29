package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse {

    @JsonProperty("results")
    private final List<ProductCardPhysicalDeleteResultsProductCardDeleteResult> results;
    @JsonProperty("pagination")
    private final ProductCardPhysicalDeleteResultsPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse(
            @JsonProperty("results") List<ProductCardPhysicalDeleteResultsProductCardDeleteResult> results,
            @JsonProperty("pagination") ProductCardPhysicalDeleteResultsPaginationResult pagination) {
        this.results = results;
        this.pagination = pagination;
    }

    public List<ProductCardPhysicalDeleteResultsProductCardDeleteResult> results() {
        return this.results;
    }

    public ProductCardPhysicalDeleteResultsPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse)) {
            return false;
        }
        ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse other = (ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse) obj;
        return java.util.Objects.equals(this.results, other.results)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.results, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse[")
                .append("results=").append(this.results)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (results == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse.results is required");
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
                    "ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ProductCardPhysicalDeleteResultsProductCardDeleteResult> results;
        private ProductCardPhysicalDeleteResultsPaginationResult pagination;

        public Builder results(List<ProductCardPhysicalDeleteResultsProductCardDeleteResult> value) {
            this.results = value;
            return this;
        }

        public Builder pagination(ProductCardPhysicalDeleteResultsPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse build() {
            return new ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse(results, pagination);
        }
    }
}
