package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportOperationListRequest {

    @JsonProperty("report_id")
    private final String reportId;
    @JsonProperty("types")
    private final List<ReportOperationType> types;
    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Long limit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportOperationListRequest(@JsonProperty("report_id") String reportId,
            @JsonProperty("types") List<ReportOperationType> types,
            @JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Long limit) {
        this.reportId = reportId;
        this.types = types;
        this.cursor = cursor;
        this.limit = limit;
    }

    public String reportId() {
        return this.reportId;
    }

    public List<ReportOperationType> types() {
        return this.types;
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
        if (!(obj instanceof ReportOperationListRequest)) {
            return false;
        }
        ReportOperationListRequest other = (ReportOperationListRequest) obj;
        return java.util.Objects.equals(this.reportId, other.reportId)
                && java.util.Objects.equals(this.types, other.types)
                && java.util.Objects.equals(this.cursor, other.cursor)
                && java.util.Objects.equals(this.limit, other.limit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reportId, this.types, this.cursor, this.limit);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReportOperationListRequest[")
                .append("reportId=").append(this.reportId)
                .append(", types=").append(this.types)
                .append(", cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("300");

    public void validate() {
        if (reportId == null) {
            throw new IllegalArgumentException("ReportOperationListRequest.reportId is required");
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

        private String reportId;
        private List<ReportOperationType> types;
        private String cursor;
        private Long limit;

        public Builder reportId(String value) {
            this.reportId = value;
            return this;
        }

        public Builder types(List<ReportOperationType> value) {
            this.types = value;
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

        public ReportOperationListRequest build() {
            return new ReportOperationListRequest(reportId, types, cursor, limit);
        }
    }
}
