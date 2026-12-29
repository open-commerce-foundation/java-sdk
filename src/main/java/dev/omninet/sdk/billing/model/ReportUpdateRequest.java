package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportUpdateRequest {

    @JsonProperty("report_id")
    private final String reportId;
    @JsonProperty("state")
    private final ReportUpdateState state;
    @JsonProperty("comment")
    private final String comment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportUpdateRequest(@JsonProperty("report_id") String reportId,
            @JsonProperty("state") ReportUpdateState state,
            @JsonProperty("comment") String comment) {
        this.reportId = reportId;
        this.state = state;
        this.comment = comment;
    }

    public String reportId() {
        return this.reportId;
    }

    public ReportUpdateState state() {
        return this.state;
    }

    public String comment() {
        return this.comment;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportUpdateRequest)) {
            return false;
        }
        ReportUpdateRequest other = (ReportUpdateRequest) obj;
        return java.util.Objects.equals(this.reportId, other.reportId)
                && java.util.Objects.equals(this.state, other.state)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reportId, this.state, this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReportUpdateRequest[")
                .append("reportId=").append(this.reportId)
                .append(", state=").append(this.state)
                .append(", comment=").append(this.comment)
                .append(']').toString();
    }

    public void validate() {
        if (reportId == null) {
            throw new IllegalArgumentException("ReportUpdateRequest.reportId is required");
        }

        if (state == null) {
            throw new IllegalArgumentException("ReportUpdateRequest.state is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String reportId;
        private ReportUpdateState state;
        private String comment;

        public Builder reportId(String value) {
            this.reportId = value;
            return this;
        }

        public Builder state(ReportUpdateState value) {
            this.state = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public ReportUpdateRequest build() {
            return new ReportUpdateRequest(reportId, state, comment);
        }
    }
}
