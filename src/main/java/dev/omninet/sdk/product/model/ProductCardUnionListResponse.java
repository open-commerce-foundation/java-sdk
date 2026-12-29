package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionListResponse {

    @JsonProperty("unions")
    private final List<ProductCardUnionListUnionData> unions;
    @JsonProperty("pagination")
    private final ProductCardUnionListPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionListResponse(@JsonProperty("unions") List<ProductCardUnionListUnionData> unions,
            @JsonProperty("pagination") ProductCardUnionListPaginationResult pagination) {
        this.unions = unions;
        this.pagination = pagination;
    }

    public List<ProductCardUnionListUnionData> unions() {
        return this.unions;
    }

    public ProductCardUnionListPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardUnionListResponse)) {
            return false;
        }
        ProductCardUnionListResponse other = (ProductCardUnionListResponse) obj;
        return java.util.Objects.equals(this.unions, other.unions)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.unions, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionListResponse[")
                .append("unions=").append(this.unions)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (unions == null) {
            throw new IllegalArgumentException("ProductCardUnionListResponse.unions is required");
        }
        if (unions != null) {
            for (var item2 : unions) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException("ProductCardUnionListResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ProductCardUnionListUnionData> unions;
        private ProductCardUnionListPaginationResult pagination;

        public Builder unions(List<ProductCardUnionListUnionData> value) {
            this.unions = value;
            return this;
        }

        public Builder pagination(ProductCardUnionListPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public ProductCardUnionListResponse build() {
            return new ProductCardUnionListResponse(unions, pagination);
        }
    }
}
