package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardSaleChangeLogRequest {

    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("filter")
    private final ProductCardSaleChangeLogRequestFilter filter;
    @JsonProperty("pagination")
    private final ProductCardSaleChangeLogPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardSaleChangeLogRequest(
            @JsonProperty("filter") ProductCardSaleChangeLogRequestFilter filter,
            @JsonProperty("pagination") ProductCardSaleChangeLogPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public ProductCardSaleChangeLogRequestFilter filter() {
        return this.filter;
    }

    public ProductCardSaleChangeLogPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardSaleChangeLogRequest)) {
            return false;
        }
        ProductCardSaleChangeLogRequest other = (ProductCardSaleChangeLogRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardSaleChangeLogRequest[")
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

        private ProductCardSaleChangeLogRequestFilter filter;
        private ProductCardSaleChangeLogPagination pagination;

        public Builder filter(ProductCardSaleChangeLogRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(ProductCardSaleChangeLogPagination value) {
            this.pagination = value;
            return this;
        }

        public ProductCardSaleChangeLogRequest build() {
            return new ProductCardSaleChangeLogRequest(filter, pagination);
        }
    }
}
