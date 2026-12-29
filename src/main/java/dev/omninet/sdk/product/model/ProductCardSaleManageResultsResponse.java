package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardSaleManageResultsResponse {

    @JsonProperty("results")
    private final List<ProductCardSaleManageResultsProductCardSaleManageResult> results;
    @JsonProperty("pagination")
    private final ProductCardSaleManageResultsPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardSaleManageResultsResponse(
            @JsonProperty("results") List<ProductCardSaleManageResultsProductCardSaleManageResult> results,
            @JsonProperty("pagination") ProductCardSaleManageResultsPaginationResult pagination) {
        this.results = results;
        this.pagination = pagination;
    }

    public List<ProductCardSaleManageResultsProductCardSaleManageResult> results() {
        return this.results;
    }

    public ProductCardSaleManageResultsPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardSaleManageResultsResponse)) {
            return false;
        }
        ProductCardSaleManageResultsResponse other = (ProductCardSaleManageResultsResponse) obj;
        return java.util.Objects.equals(this.results, other.results)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.results, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardSaleManageResultsResponse[")
                .append("results=").append(this.results)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (results == null) {
            throw new IllegalArgumentException("ProductCardSaleManageResultsResponse.results is required");
        }
        if (results != null) {
            for (var item2 : results) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException("ProductCardSaleManageResultsResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ProductCardSaleManageResultsProductCardSaleManageResult> results;
        private ProductCardSaleManageResultsPaginationResult pagination;

        public Builder results(List<ProductCardSaleManageResultsProductCardSaleManageResult> value) {
            this.results = value;
            return this;
        }

        public Builder pagination(ProductCardSaleManageResultsPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public ProductCardSaleManageResultsResponse build() {
            return new ProductCardSaleManageResultsResponse(results, pagination);
        }
    }
}
