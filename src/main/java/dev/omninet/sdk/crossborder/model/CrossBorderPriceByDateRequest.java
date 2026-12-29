package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderPriceByDateRequest {

    @JsonProperty("filter")
    private final CrossBorderPriceByDateFilter filter;
    @JsonProperty("currency")
    private final String currency;
    @JsonProperty("date")
    private final OffsetDateTime date;
    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Integer limit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderPriceByDateRequest(@JsonProperty("filter") CrossBorderPriceByDateFilter filter,
            @JsonProperty("currency") String currency,
            @JsonProperty("date") OffsetDateTime date,
            @JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Integer limit) {
        this.filter = filter;
        this.currency = currency;
        this.date = date;
        this.cursor = cursor;
        this.limit = limit;
    }

    public CrossBorderPriceByDateFilter filter() {
        return this.filter;
    }

    public String currency() {
        return this.currency;
    }

    public OffsetDateTime date() {
        return this.date;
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
        if (!(obj instanceof CrossBorderPriceByDateRequest)) {
            return false;
        }
        CrossBorderPriceByDateRequest other = (CrossBorderPriceByDateRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.currency, other.currency)
                && java.util.Objects.equals(this.date, other.date)
                && java.util.Objects.equals(this.cursor, other.cursor)
                && java.util.Objects.equals(this.limit, other.limit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.currency, this.date, this.cursor, this.limit);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderPriceByDateRequest[")
                .append("filter=").append(this.filter)
                .append(", currency=").append(this.currency)
                .append(", date=").append(this.date)
                .append(", cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("300");

    public void validate() {
        if (filter == null) {
            throw new IllegalArgumentException("CrossBorderPriceByDateRequest.filter is required");
        }
        if (filter != null) {
            filter.validate();
        }

        if (currency == null) {
            throw new IllegalArgumentException("CrossBorderPriceByDateRequest.currency is required");
        }
        if (currency != null && currency.codePointCount(0, currency.length()) < 3) {
            throw new IllegalArgumentException("currency minLength 3");
        }
        if (currency != null && currency.codePointCount(0, currency.length()) > 3) {
            throw new IllegalArgumentException("currency maxLength 3");
        }

        if (date == null) {
            throw new IllegalArgumentException("CrossBorderPriceByDateRequest.date is required");
        }

        if (limit == null) {
            throw new IllegalArgumentException("CrossBorderPriceByDateRequest.limit is required");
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

        private CrossBorderPriceByDateFilter filter;
        private String currency;
        private OffsetDateTime date;
        private String cursor;
        private Integer limit;

        public Builder filter(CrossBorderPriceByDateFilter value) {
            this.filter = value;
            return this;
        }

        public Builder currency(String value) {
            this.currency = value;
            return this;
        }

        public Builder date(OffsetDateTime value) {
            this.date = value;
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

        public CrossBorderPriceByDateRequest build() {
            return new CrossBorderPriceByDateRequest(filter, currency, date, cursor, limit);
        }
    }
}
