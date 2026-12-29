package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderReportExportCreateRequest {

    @JsonProperty("report_type")
    private final CrossBorderReportType reportType;
    @JsonProperty("period_from")
    private final String periodFrom;
    @JsonProperty("period_to")
    private final String periodTo;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderReportExportCreateRequest(@JsonProperty("report_type") CrossBorderReportType reportType,
            @JsonProperty("period_from") String periodFrom,
            @JsonProperty("period_to") String periodTo) {
        this.reportType = reportType;
        this.periodFrom = periodFrom;
        this.periodTo = periodTo;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderReportExportCreateRequest)) {
            return false;
        }
        CrossBorderReportExportCreateRequest other = (CrossBorderReportExportCreateRequest) obj;
        return java.util.Objects.equals(this.reportType, other.reportType)
                && java.util.Objects.equals(this.periodFrom, other.periodFrom)
                && java.util.Objects.equals(this.periodTo, other.periodTo);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reportType, this.periodFrom, this.periodTo);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderReportExportCreateRequest[")
                .append("reportType=").append(this.reportType)
                .append(", periodFrom=").append(this.periodFrom)
                .append(", periodTo=").append(this.periodTo)
                .append(']').toString();
    }

    public void validate() {
        if (reportType == null) {
            throw new IllegalArgumentException("CrossBorderReportExportCreateRequest.reportType is required");
        }

        if (periodFrom == null) {
            throw new IllegalArgumentException("CrossBorderReportExportCreateRequest.periodFrom is required");
        }

        if (periodTo == null) {
            throw new IllegalArgumentException("CrossBorderReportExportCreateRequest.periodTo is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private CrossBorderReportType reportType;
        private String periodFrom;
        private String periodTo;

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

        public CrossBorderReportExportCreateRequest build() {
            return new CrossBorderReportExportCreateRequest(reportType, periodFrom, periodTo);
        }
    }
}
