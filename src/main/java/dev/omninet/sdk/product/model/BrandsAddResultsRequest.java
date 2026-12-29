package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsAddResultsRequest {

    @JsonProperty("filter")
    private final BrandsAddResultsRequestFilter filter;
    @JsonProperty("pagination")
    private final BrandsAddResultsPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsAddResultsRequest(@JsonProperty("filter") BrandsAddResultsRequestFilter filter,
            @JsonProperty("pagination") BrandsAddResultsPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public BrandsAddResultsRequestFilter filter() {
        return this.filter;
    }

    public BrandsAddResultsPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrandsAddResultsRequest)) {
            return false;
        }
        BrandsAddResultsRequest other = (BrandsAddResultsRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsAddResultsRequest[")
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

        private BrandsAddResultsRequestFilter filter;
        private BrandsAddResultsPagination pagination;

        public Builder filter(BrandsAddResultsRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(BrandsAddResultsPagination value) {
            this.pagination = value;
            return this;
        }

        public BrandsAddResultsRequest build() {
            return new BrandsAddResultsRequest(filter, pagination);
        }
    }
}
