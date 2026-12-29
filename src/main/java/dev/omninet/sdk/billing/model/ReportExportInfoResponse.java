package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportExportInfoResponse {

    @JsonProperty("export_id")
    private final String exportId;
    @JsonProperty("report_type")
    private final ReportExportType reportType;
    @JsonProperty("period_from")
    private final String periodFrom;
    @JsonProperty("period_to")
    private final String periodTo;
    @JsonProperty("status")
    private final ReportExportStatus status;
    @JsonProperty("file")
    private final ReportExportFile file;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportExportInfoResponse(@JsonProperty("export_id") String exportId,
            @JsonProperty("report_type") ReportExportType reportType,
            @JsonProperty("period_from") String periodFrom,
            @JsonProperty("period_to") String periodTo,
            @JsonProperty("status") ReportExportStatus status,
            @JsonProperty("file") ReportExportFile file) {
        this.exportId = exportId;
        this.reportType = reportType;
        this.periodFrom = periodFrom;
        this.periodTo = periodTo;
        this.status = status;
        this.file = file;
    }

    public String exportId() {
        return this.exportId;
    }

    public ReportExportType reportType() {
        return this.reportType;
    }

    public String periodFrom() {
        return this.periodFrom;
    }

    public String periodTo() {
        return this.periodTo;
    }

    public ReportExportStatus status() {
        return this.status;
    }

    public ReportExportFile file() {
        return this.file;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportExportInfoResponse)) {
            return false;
        }
        ReportExportInfoResponse other = (ReportExportInfoResponse) obj;
        return java.util.Objects.equals(this.exportId, other.exportId)
                && java.util.Objects.equals(this.reportType, other.reportType)
                && java.util.Objects.equals(this.periodFrom, other.periodFrom)
                && java.util.Objects.equals(this.periodTo, other.periodTo)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.file, other.file);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.exportId, this.reportType, this.periodFrom, this.periodTo,
                this.status, this.file);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReportExportInfoResponse[")
                .append("exportId=").append(this.exportId)
                .append(", reportType=").append(this.reportType)
                .append(", periodFrom=").append(this.periodFrom)
                .append(", periodTo=").append(this.periodTo)
                .append(", status=").append(this.status)
                .append(", file=").append(this.file)
                .append(']').toString();
    }

    public void validate() {
        if (file != null) {
            file.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String exportId;
        private ReportExportType reportType;
        private String periodFrom;
        private String periodTo;
        private ReportExportStatus status;
        private ReportExportFile file;

        public Builder exportId(String value) {
            this.exportId = value;
            return this;
        }

        public Builder reportType(ReportExportType value) {
            this.reportType = value;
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

        public Builder status(ReportExportStatus value) {
            this.status = value;
            return this;
        }

        public Builder file(ReportExportFile value) {
            this.file = value;
            return this;
        }

        public ReportExportInfoResponse build() {
            return new ReportExportInfoResponse(exportId, reportType, periodFrom, periodTo, status, file);
        }
    }
}
