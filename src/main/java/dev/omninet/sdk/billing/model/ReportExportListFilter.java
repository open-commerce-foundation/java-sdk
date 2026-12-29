package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportExportListFilter {

    @JsonProperty("report_type")
    private final List<ReportExportType> reportType;
    @JsonProperty("status")
    private final List<ReportExportStatus> status;
    @JsonProperty("created_since")
    private final OffsetDateTime createdSince;
    @JsonProperty("created_to")
    private final OffsetDateTime createdTo;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportExportListFilter(@JsonProperty("report_type") List<ReportExportType> reportType,
            @JsonProperty("status") List<ReportExportStatus> status,
            @JsonProperty("created_since") OffsetDateTime createdSince,
            @JsonProperty("created_to") OffsetDateTime createdTo) {
        this.reportType = reportType;
        this.status = status;
        this.createdSince = createdSince;
        this.createdTo = createdTo;
    }

    public List<ReportExportType> reportType() {
        return this.reportType;
    }

    public List<ReportExportStatus> status() {
        return this.status;
    }

    public OffsetDateTime createdSince() {
        return this.createdSince;
    }

    public OffsetDateTime createdTo() {
        return this.createdTo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportExportListFilter)) {
            return false;
        }
        ReportExportListFilter other = (ReportExportListFilter) obj;
        return java.util.Objects.equals(this.reportType, other.reportType)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.createdSince, other.createdSince)
                && java.util.Objects.equals(this.createdTo, other.createdTo);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reportType, this.status, this.createdSince, this.createdTo);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReportExportListFilter[")
                .append("reportType=").append(this.reportType)
                .append(", status=").append(this.status)
                .append(", createdSince=").append(this.createdSince)
                .append(", createdTo=").append(this.createdTo)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ReportExportType> reportType;
        private List<ReportExportStatus> status;
        private OffsetDateTime createdSince;
        private OffsetDateTime createdTo;

        public Builder reportType(List<ReportExportType> value) {
            this.reportType = value;
            return this;
        }

        public Builder status(List<ReportExportStatus> value) {
            this.status = value;
            return this;
        }

        public Builder createdSince(OffsetDateTime value) {
            this.createdSince = value;
            return this;
        }

        public Builder createdTo(OffsetDateTime value) {
            this.createdTo = value;
            return this;
        }

        public ReportExportListFilter build() {
            return new ReportExportListFilter(reportType, status, createdSince, createdTo);
        }
    }
}
