package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsSearchResponse {

    @JsonProperty("brands")
    private final List<BrandsSearchBrand> brands;
    @JsonProperty("pagination")
    private final BrandsSearchPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsSearchResponse(@JsonProperty("brands") List<BrandsSearchBrand> brands,
            @JsonProperty("pagination") BrandsSearchPaginationResult pagination) {
        this.brands = brands;
        this.pagination = pagination;
    }

    public List<BrandsSearchBrand> brands() {
        return this.brands;
    }

    public BrandsSearchPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrandsSearchResponse)) {
            return false;
        }
        BrandsSearchResponse other = (BrandsSearchResponse) obj;
        return java.util.Objects.equals(this.brands, other.brands)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.brands, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsSearchResponse[")
                .append("brands=").append(this.brands)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (brands == null) {
            throw new IllegalArgumentException("BrandsSearchResponse.brands is required");
        }
        if (brands != null) {
            for (var item2 : brands) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException("BrandsSearchResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<BrandsSearchBrand> brands;
        private BrandsSearchPaginationResult pagination;

        public Builder brands(List<BrandsSearchBrand> value) {
            this.brands = value;
            return this;
        }

        public Builder pagination(BrandsSearchPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public BrandsSearchResponse build() {
            return new BrandsSearchResponse(brands, pagination);
        }
    }
}
