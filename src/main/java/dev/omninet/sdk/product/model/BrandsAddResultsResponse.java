package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsAddResultsResponse {

    @JsonProperty("results")
    private final List<BrandsAddResultsBrandResult> results;
    @JsonProperty("pagination")
    private final BrandsAddResultsPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsAddResultsResponse(@JsonProperty("results") List<BrandsAddResultsBrandResult> results,
            @JsonProperty("pagination") BrandsAddResultsPaginationResult pagination) {
        this.results = results;
        this.pagination = pagination;
    }

    public List<BrandsAddResultsBrandResult> results() {
        return this.results;
    }

    public BrandsAddResultsPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrandsAddResultsResponse)) {
            return false;
        }
        BrandsAddResultsResponse other = (BrandsAddResultsResponse) obj;
        return java.util.Objects.equals(this.results, other.results)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.results, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsAddResultsResponse[")
                .append("results=").append(this.results)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (results == null) {
            throw new IllegalArgumentException("BrandsAddResultsResponse.results is required");
        }
        if (results != null) {
            for (var item2 : results) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException("BrandsAddResultsResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<BrandsAddResultsBrandResult> results;
        private BrandsAddResultsPaginationResult pagination;

        public Builder results(List<BrandsAddResultsBrandResult> value) {
            this.results = value;
            return this;
        }

        public Builder pagination(BrandsAddResultsPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public BrandsAddResultsResponse build() {
            return new BrandsAddResultsResponse(results, pagination);
        }
    }
}
