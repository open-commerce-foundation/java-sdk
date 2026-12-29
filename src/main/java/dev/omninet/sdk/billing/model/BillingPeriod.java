package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BillingPeriod {

    @JsonProperty("report_id")
    private final String reportId;
    @JsonProperty("period_from")
    private final String periodFrom;
    @JsonProperty("period_to")
    private final String periodTo;
    @JsonProperty("status")
    private final PeriodStatus status;
    @JsonProperty("status_changed_at")
    private final OffsetDateTime statusChangedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BillingPeriod(@JsonProperty("report_id") String reportId,
            @JsonProperty("period_from") String periodFrom,
            @JsonProperty("period_to") String periodTo,
            @JsonProperty("status") PeriodStatus status,
            @JsonProperty("status_changed_at") OffsetDateTime statusChangedAt) {
        this.reportId = reportId;
        this.periodFrom = periodFrom;
        this.periodTo = periodTo;
        this.status = status;
        this.statusChangedAt = statusChangedAt;
    }

    public String reportId() {
        return this.reportId;
    }

    public String periodFrom() {
        return this.periodFrom;
    }

    public String periodTo() {
        return this.periodTo;
    }

    public PeriodStatus status() {
        return this.status;
    }

    public OffsetDateTime statusChangedAt() {
        return this.statusChangedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BillingPeriod)) {
            return false;
        }
        BillingPeriod other = (BillingPeriod) obj;
        return java.util.Objects.equals(this.reportId, other.reportId)
                && java.util.Objects.equals(this.periodFrom, other.periodFrom)
                && java.util.Objects.equals(this.periodTo, other.periodTo)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.statusChangedAt, other.statusChangedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reportId, this.periodFrom, this.periodTo, this.status,
                this.statusChangedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("BillingPeriod[")
                .append("reportId=").append(this.reportId)
                .append(", periodFrom=").append(this.periodFrom)
                .append(", periodTo=").append(this.periodTo)
                .append(", status=").append(this.status)
                .append(", statusChangedAt=").append(this.statusChangedAt)
                .append(']').toString();
    }

    public void validate() {
        if (reportId == null) {
            throw new IllegalArgumentException("BillingPeriod.reportId is required");
        }

        if (periodFrom == null) {
            throw new IllegalArgumentException("BillingPeriod.periodFrom is required");
        }

        if (periodTo == null) {
            throw new IllegalArgumentException("BillingPeriod.periodTo is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("BillingPeriod.status is required");
        }

        if (statusChangedAt == null) {
            throw new IllegalArgumentException("BillingPeriod.statusChangedAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String reportId;
        private String periodFrom;
        private String periodTo;
        private PeriodStatus status;
        private OffsetDateTime statusChangedAt;

        public Builder reportId(String value) {
            this.reportId = value;
            return this;
        }

        public Builder periodFrom(String value) {
            this.periodFrom = value;
            return this;
        }

        public Builder periodTo(String value) {
            this.periodTo = value;
            return this;
        }

        public Builder status(PeriodStatus value) {
            this.status = value;
            return this;
        }

        public Builder statusChangedAt(OffsetDateTime value) {
            this.statusChangedAt = value;
            return this;
        }

        public BillingPeriod build() {
            return new BillingPeriod(reportId, periodFrom, periodTo, status, statusChangedAt);
        }
    }
}
