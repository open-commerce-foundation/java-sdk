package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequest {

    @JsonProperty("filter")
    private final ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter filter;
    @JsonProperty("pagination")
    private final ProductCardPhysicalDeleteResultsPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequest(
            @JsonProperty("filter") ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter filter,
            @JsonProperty("pagination") ProductCardPhysicalDeleteResultsPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter filter() {
        return this.filter;
    }

    public ProductCardPhysicalDeleteResultsPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequest)) {
            return false;
        }
        ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequest other = (ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequest[")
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

        private ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter filter;
        private ProductCardPhysicalDeleteResultsPagination pagination;

        public Builder filter(ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(ProductCardPhysicalDeleteResultsPagination value) {
            this.pagination = value;
            return this;
        }

        public ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequest build() {
            return new ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequest(filter, pagination);
        }
    }
}
