package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListProductCardsListRequest {

    @JsonProperty("filter")
    private final ProductCardPhysicalListProductCardsListRequestFilter filter;
    @JsonProperty("pagination")
    private final ProductCardPhysicalListPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListProductCardsListRequest(
            @JsonProperty("filter") ProductCardPhysicalListProductCardsListRequestFilter filter,
            @JsonProperty("pagination") ProductCardPhysicalListPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public ProductCardPhysicalListProductCardsListRequestFilter filter() {
        return this.filter;
    }

    public ProductCardPhysicalListPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalListProductCardsListRequest)) {
            return false;
        }
        ProductCardPhysicalListProductCardsListRequest other = (ProductCardPhysicalListProductCardsListRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalListProductCardsListRequest[")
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

        private ProductCardPhysicalListProductCardsListRequestFilter filter;
        private ProductCardPhysicalListPagination pagination;

        public Builder filter(ProductCardPhysicalListProductCardsListRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(ProductCardPhysicalListPagination value) {
            this.pagination = value;
            return this;
        }

        public ProductCardPhysicalListProductCardsListRequest build() {
            return new ProductCardPhysicalListProductCardsListRequest(filter, pagination);
        }
    }
}
