package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerRequestStatusListRequest {

    @JsonProperty("filter")
    private final PartnerRequestStatusListFilter filter;
    @JsonProperty("limit")
    private final Integer limit;
    @JsonProperty("cursor")
    private final String cursor;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerRequestStatusListRequest(@JsonProperty("filter") PartnerRequestStatusListFilter filter,
            @JsonProperty("limit") Integer limit,
            @JsonProperty("cursor") String cursor) {
        this.filter = filter;
        this.limit = limit;
        this.cursor = cursor;
    }

    public PartnerRequestStatusListFilter filter() {
        return this.filter;
    }

    public Integer limit() {
        return this.limit;
    }

    public String cursor() {
        return this.cursor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerRequestStatusListRequest)) {
            return false;
        }
        PartnerRequestStatusListRequest other = (PartnerRequestStatusListRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.limit, other.limit)
                && java.util.Objects.equals(this.cursor, other.cursor);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.limit, this.cursor);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerRequestStatusListRequest[")
                .append("filter=").append(this.filter)
                .append(", limit=").append(this.limit)
                .append(", cursor=").append(this.cursor)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("300");

    public void validate() {
        if (filter == null) {
            throw new IllegalArgumentException("PartnerRequestStatusListRequest.filter is required");
        }
        if (filter != null) {
            filter.validate();
        }

        if (limit == null) {
            throw new IllegalArgumentException("PartnerRequestStatusListRequest.limit is required");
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

        private PartnerRequestStatusListFilter filter;
        private Integer limit;
        private String cursor;

        public Builder filter(PartnerRequestStatusListFilter value) {
            this.filter = value;
            return this;
        }

        public Builder limit(Integer value) {
            this.limit = value;
            return this;
        }

        public Builder cursor(String value) {
            this.cursor = value;
            return this;
        }

        public PartnerRequestStatusListRequest build() {
            return new PartnerRequestStatusListRequest(filter, limit, cursor);
        }
    }
}
