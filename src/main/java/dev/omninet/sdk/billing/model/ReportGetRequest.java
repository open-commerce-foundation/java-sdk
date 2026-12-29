package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportGetRequest {

    @JsonProperty("report_id")
    private final String reportId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportGetRequest(@JsonProperty("report_id") String reportId) {
        this.reportId = reportId;
    }

    public String reportId() {
        return this.reportId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportGetRequest)) {
            return false;
        }
        ReportGetRequest other = (ReportGetRequest) obj;
        return java.util.Objects.equals(this.reportId, other.reportId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reportId);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReportGetRequest[")
                .append("reportId=").append(this.reportId)
                .append(']').toString();
    }

    public void validate() {
        if (reportId == null) {
            throw new IllegalArgumentException("ReportGetRequest.reportId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String reportId;

        public Builder reportId(String value) {
            this.reportId = value;
            return this;
        }

        public ReportGetRequest build() {
            return new ReportGetRequest(reportId);
        }
    }
}
