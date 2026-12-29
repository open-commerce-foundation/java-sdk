package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderReportExportInfoResponse {

    @JsonProperty("export_id")
    private final String exportId;
    @JsonProperty("report_type")
    private final CrossBorderReportType reportType;
    @JsonProperty("period_from")
    private final String periodFrom;
    @JsonProperty("period_to")
    private final String periodTo;
    @JsonProperty("status")
    private final CrossBorderReportStatus status;
    @JsonProperty("file")
    private final CrossBorderReportFile file;
    @JsonProperty("errors")
    private final List<CrossBorderFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderReportExportInfoResponse(@JsonProperty("export_id") String exportId,
            @JsonProperty("report_type") CrossBorderReportType reportType,
            @JsonProperty("period_from") String periodFrom,
            @JsonProperty("period_to") String periodTo,
            @JsonProperty("status") CrossBorderReportStatus status,
            @JsonProperty("file") CrossBorderReportFile file,
            @JsonProperty("errors") List<CrossBorderFieldError> errors) {
        this.exportId = exportId;
        this.reportType = reportType;
        this.periodFrom = periodFrom;
        this.periodTo = periodTo;
        this.status = status;
        this.file = file;
        this.errors = errors;
    }

    public String exportId() {
        return this.exportId;
    }

    public CrossBorderReportType reportType() {
        return this.reportType;
    }

    public String periodFrom() {
        return this.periodFrom;
    }

    public String periodTo() {
        return this.periodTo;
    }

    public CrossBorderReportStatus status() {
        return this.status;
    }

    public CrossBorderReportFile file() {
        return this.file;
    }

    public List<CrossBorderFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderReportExportInfoResponse)) {
            return false;
        }
        CrossBorderReportExportInfoResponse other = (CrossBorderReportExportInfoResponse) obj;
        return java.util.Objects.equals(this.exportId, other.exportId)
                && java.util.Objects.equals(this.reportType, other.reportType)
                && java.util.Objects.equals(this.periodFrom, other.periodFrom)
                && java.util.Objects.equals(this.periodTo, other.periodTo)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.file, other.file)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.exportId, this.reportType, this.periodFrom, this.periodTo,
                this.status, this.file, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderReportExportInfoResponse[")
                .append("exportId=").append(this.exportId)
                .append(", reportType=").append(this.reportType)
                .append(", periodFrom=").append(this.periodFrom)
                .append(", periodTo=").append(this.periodTo)
                .append(", status=").append(this.status)
                .append(", file=").append(this.file)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (file != null) {
            file.validate();
        }

        if (errors != null) {
            for (var item2 : errors) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String exportId;
        private CrossBorderReportType reportType;
        private String periodFrom;
        private String periodTo;
        private CrossBorderReportStatus status;
        private CrossBorderReportFile file;
        private List<CrossBorderFieldError> errors;

        public Builder exportId(String value) {
            this.exportId = value;
            return this;
        }

        public Builder reportType(CrossBorderReportType value) {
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

        public Builder status(CrossBorderReportStatus value) {
            this.status = value;
            return this;
        }

        public Builder file(CrossBorderReportFile value) {
            this.file = value;
            return this;
        }

        public Builder errors(List<CrossBorderFieldError> value) {
            this.errors = value;
            return this;
        }

        public CrossBorderReportExportInfoResponse build() {
            return new CrossBorderReportExportInfoResponse(exportId, reportType, periodFrom, periodTo, status,
                    file, errors);
        }
    }
}
