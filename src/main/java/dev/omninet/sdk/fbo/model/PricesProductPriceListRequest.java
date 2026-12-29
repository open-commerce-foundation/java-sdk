package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PricesProductPriceListRequest {

    @JsonProperty("filter")
    private final PricesProductPriceListFilter filter;
    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Integer limit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PricesProductPriceListRequest(@JsonProperty("filter") PricesProductPriceListFilter filter,
            @JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Integer limit) {
        this.filter = filter;
        this.cursor = cursor;
        this.limit = limit;
    }

    public PricesProductPriceListFilter filter() {
        return this.filter;
    }

    public String cursor() {
        return this.cursor;
    }

    public Integer limit() {
        return this.limit;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PricesProductPriceListRequest)) {
            return false;
        }
        PricesProductPriceListRequest other = (PricesProductPriceListRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.cursor, other.cursor)
                && java.util.Objects.equals(this.limit, other.limit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.cursor, this.limit);
    }

    @Override
    public String toString() {
        return new StringBuilder("PricesProductPriceListRequest[")
                .append("filter=").append(this.filter)
                .append(", cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(']').toString();
    }

    public void validate() {
        if (filter == null) {
            throw new IllegalArgumentException("PricesProductPriceListRequest.filter is required");
        }
        if (filter != null) {
            filter.validate();
        }

        if (limit == null) {
            throw new IllegalArgumentException("PricesProductPriceListRequest.limit is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private PricesProductPriceListFilter filter;
        private String cursor;
        private Integer limit;

        public Builder filter(PricesProductPriceListFilter value) {
            this.filter = value;
            return this;
        }

        public Builder cursor(String value) {
            this.cursor = value;
            return this;
        }

        public Builder limit(Integer value) {
            this.limit = value;
            return this;
        }

        public PricesProductPriceListRequest build() {
            return new PricesProductPriceListRequest(filter, cursor, limit);
        }
    }
}
