package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderMerchantInfoGetRequest {

    @JsonProperty("filter")
    private final CrossBorderMerchantInfoFilter filter;
    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Integer limit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderMerchantInfoGetRequest(@JsonProperty("filter") CrossBorderMerchantInfoFilter filter,
            @JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Integer limit) {
        this.filter = filter;
        this.cursor = cursor;
        this.limit = limit;
    }

    public CrossBorderMerchantInfoFilter filter() {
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
        if (!(obj instanceof CrossBorderMerchantInfoGetRequest)) {
            return false;
        }
        CrossBorderMerchantInfoGetRequest other = (CrossBorderMerchantInfoGetRequest) obj;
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
        return new StringBuilder("CrossBorderMerchantInfoGetRequest[")
                .append("filter=").append(this.filter)
                .append(", cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("300");

    public void validate() {
        if (filter == null) {
            throw new IllegalArgumentException("CrossBorderMerchantInfoGetRequest.filter is required");
        }
        if (filter != null) {
            filter.validate();
        }

        if (limit == null) {
            throw new IllegalArgumentException("CrossBorderMerchantInfoGetRequest.limit is required");
        }
        if (limit != null && BigDecimal.valueOf(limit.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("limit minimum 1");
        }
        if (limit != null && BigDecimal.valueOf(limit.longValue()).compareTo(BOUND_1) > 0) {
            throw new IllegalArgumentException("limit maximum 300");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private CrossBorderMerchantInfoFilter filter;
        private String cursor;
        private Integer limit;

        public Builder filter(CrossBorderMerchantInfoFilter value) {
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

        public CrossBorderMerchantInfoGetRequest build() {
            return new CrossBorderMerchantInfoGetRequest(filter, cursor, limit);
        }
    }
}
