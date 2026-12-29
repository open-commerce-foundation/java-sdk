package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportUpdateResponse {

    @JsonProperty("report_id")
    private final String reportId;
    @JsonProperty("state")
    private final ReportState state;
    @JsonProperty("state_changed_at")
    private final OffsetDateTime stateChangedAt;
    @JsonProperty("errors")
    private final List<ReportUpdateError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportUpdateResponse(@JsonProperty("report_id") String reportId,
            @JsonProperty("state") ReportState state,
            @JsonProperty("state_changed_at") OffsetDateTime stateChangedAt,
            @JsonProperty("errors") List<ReportUpdateError> errors) {
        this.reportId = reportId;
        this.state = state;
        this.stateChangedAt = stateChangedAt;
        this.errors = errors;
    }

    public String reportId() {
        return this.reportId;
    }

    public ReportState state() {
        return this.state;
    }

    public OffsetDateTime stateChangedAt() {
        return this.stateChangedAt;
    }

    public List<ReportUpdateError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportUpdateResponse)) {
            return false;
        }
        ReportUpdateResponse other = (ReportUpdateResponse) obj;
        return java.util.Objects.equals(this.reportId, other.reportId)
                && java.util.Objects.equals(this.state, other.state)
                && java.util.Objects.equals(this.stateChangedAt, other.stateChangedAt)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reportId, this.state, this.stateChangedAt, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReportUpdateResponse[")
                .append("reportId=").append(this.reportId)
                .append(", state=").append(this.state)
                .append(", stateChangedAt=").append(this.stateChangedAt)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (reportId == null) {
            throw new IllegalArgumentException("ReportUpdateResponse.reportId is required");
        }

        if (state == null) {
            throw new IllegalArgumentException("ReportUpdateResponse.state is required");
        }

        if (stateChangedAt == null) {
            throw new IllegalArgumentException("ReportUpdateResponse.stateChangedAt is required");
        }

        if (errors == null) {
            throw new IllegalArgumentException("ReportUpdateResponse.errors is required");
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

        private String reportId;
        private ReportState state;
        private OffsetDateTime stateChangedAt;
        private List<ReportUpdateError> errors;

        public Builder reportId(String value) {
            this.reportId = value;
            return this;
        }

        public Builder state(ReportState value) {
            this.state = value;
            return this;
        }

        public Builder stateChangedAt(OffsetDateTime value) {
            this.stateChangedAt = value;
            return this;
        }

        public Builder errors(List<ReportUpdateError> value) {
            this.errors = value;
            return this;
        }

        public ReportUpdateResponse build() {
            return new ReportUpdateResponse(reportId, state, stateChangedAt, errors);
        }
    }
}
