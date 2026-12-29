package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PeriodListRequest {

    @JsonProperty("status")
    private final List<PeriodStatus> status;
    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Long limit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PeriodListRequest(@JsonProperty("status") List<PeriodStatus> status,
            @JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Long limit) {
        this.status = status;
        this.cursor = cursor;
        this.limit = limit;
    }

    public List<PeriodStatus> status() {
        return this.status;
    }

    public String cursor() {
        return this.cursor;
    }

    public Long limit() {
        return this.limit;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PeriodListRequest)) {
            return false;
        }
        PeriodListRequest other = (PeriodListRequest) obj;
        return java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.cursor, other.cursor)
                && java.util.Objects.equals(this.limit, other.limit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.status, this.cursor, this.limit);
    }

    @Override
    public String toString() {
        return new StringBuilder("PeriodListRequest[")
                .append("status=").append(this.status)
                .append(", cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("300");

    public void validate() {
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

        private List<PeriodStatus> status;
        private String cursor;
        private Long limit;

        public Builder status(List<PeriodStatus> value) {
            this.status = value;
            return this;
        }

        public Builder cursor(String value) {
            this.cursor = value;
            return this;
        }

        public Builder limit(Long value) {
            this.limit = value;
            return this;
        }

        public PeriodListRequest build() {
            return new PeriodListRequest(status, cursor, limit);
        }
    }
}
