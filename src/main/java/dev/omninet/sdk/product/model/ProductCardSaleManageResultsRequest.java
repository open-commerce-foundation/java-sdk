package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardSaleManageResultsRequest {

    @JsonProperty("filter")
    private final ProductCardSaleManageResultsRequestFilter filter;
    @JsonProperty("pagination")
    private final ProductCardSaleManageResultsPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardSaleManageResultsRequest(
            @JsonProperty("filter") ProductCardSaleManageResultsRequestFilter filter,
            @JsonProperty("pagination") ProductCardSaleManageResultsPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public ProductCardSaleManageResultsRequestFilter filter() {
        return this.filter;
    }

    public ProductCardSaleManageResultsPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardSaleManageResultsRequest)) {
            return false;
        }
        ProductCardSaleManageResultsRequest other = (ProductCardSaleManageResultsRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardSaleManageResultsRequest[")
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

        private ProductCardSaleManageResultsRequestFilter filter;
        private ProductCardSaleManageResultsPagination pagination;

        public Builder filter(ProductCardSaleManageResultsRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(ProductCardSaleManageResultsPagination value) {
            this.pagination = value;
            return this;
        }

        public ProductCardSaleManageResultsRequest build() {
            return new ProductCardSaleManageResultsRequest(filter, pagination);
        }
    }
}
