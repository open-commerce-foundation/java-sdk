package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportExportListRequest {

    @JsonProperty("filter")
    private final ReportExportListFilter filter;
    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Long limit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportExportListRequest(@JsonProperty("filter") ReportExportListFilter filter,
            @JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Long limit) {
        this.filter = filter;
        this.cursor = cursor;
        this.limit = limit;
    }

    public ReportExportListFilter filter() {
        return this.filter;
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
        if (!(obj instanceof ReportExportListRequest)) {
            return false;
        }
        ReportExportListRequest other = (ReportExportListRequest) obj;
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
        return new StringBuilder("ReportExportListRequest[")
                .append("filter=").append(this.filter)
                .append(", cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("300");

    public void validate() {
        if (filter != null) {
            filter.validate();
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

        private ReportExportListFilter filter;
        private String cursor;
        private Long limit;

        public Builder filter(ReportExportListFilter value) {
            this.filter = value;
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

        public ReportExportListRequest build() {
            return new ReportExportListRequest(filter, cursor, limit);
        }
    }
}
