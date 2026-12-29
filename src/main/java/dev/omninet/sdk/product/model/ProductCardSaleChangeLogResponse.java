package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardSaleChangeLogResponse {

    @JsonProperty("changelog")
    private final List<ProductCardSaleChangeLogLog> changelog;
    @JsonProperty("pagination")
    private final ProductCardSaleChangeLogPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardSaleChangeLogResponse(
            @JsonProperty("changelog") List<ProductCardSaleChangeLogLog> changelog,
            @JsonProperty("pagination") ProductCardSaleChangeLogPaginationResult pagination) {
        this.changelog = changelog;
        this.pagination = pagination;
    }

    public List<ProductCardSaleChangeLogLog> changelog() {
        return this.changelog;
    }

    public ProductCardSaleChangeLogPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardSaleChangeLogResponse)) {
            return false;
        }
        ProductCardSaleChangeLogResponse other = (ProductCardSaleChangeLogResponse) obj;
        return java.util.Objects.equals(this.changelog, other.changelog)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.changelog, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardSaleChangeLogResponse[")
                .append("changelog=").append(this.changelog)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (changelog == null) {
            throw new IllegalArgumentException("ProductCardSaleChangeLogResponse.changelog is required");
        }
        if (changelog != null) {
            for (var item2 : changelog) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException("ProductCardSaleChangeLogResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ProductCardSaleChangeLogLog> changelog;
        private ProductCardSaleChangeLogPaginationResult pagination;

        public Builder changelog(List<ProductCardSaleChangeLogLog> value) {
            this.changelog = value;
            return this;
        }

        public Builder pagination(ProductCardSaleChangeLogPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public ProductCardSaleChangeLogResponse build() {
            return new ProductCardSaleChangeLogResponse(changelog, pagination);
        }
    }
}
