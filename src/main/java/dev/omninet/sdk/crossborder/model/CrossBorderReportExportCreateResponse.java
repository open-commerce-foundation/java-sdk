package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderReportExportCreateResponse {

    @JsonProperty("export_id")
    private final String exportId;
    @JsonProperty("status")
    private final CrossBorderReportStatus status;
    @JsonProperty("errors")
    private final List<CrossBorderFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderReportExportCreateResponse(@JsonProperty("export_id") String exportId,
            @JsonProperty("status") CrossBorderReportStatus status,
            @JsonProperty("errors") List<CrossBorderFieldError> errors) {
        this.exportId = exportId;
        this.status = status;
        this.errors = errors;
    }

    public String exportId() {
        return this.exportId;
    }

    public CrossBorderReportStatus status() {
        return this.status;
    }

    public List<CrossBorderFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderReportExportCreateResponse)) {
            return false;
        }
        CrossBorderReportExportCreateResponse other = (CrossBorderReportExportCreateResponse) obj;
        return java.util.Objects.equals(this.exportId, other.exportId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.exportId, this.status, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderReportExportCreateResponse[")
                .append("exportId=").append(this.exportId)
                .append(", status=").append(this.status)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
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
        private CrossBorderReportStatus status;
        private List<CrossBorderFieldError> errors;

        public Builder exportId(String value) {
            this.exportId = value;
            return this;
        }

        public Builder status(CrossBorderReportStatus value) {
            this.status = value;
            return this;
        }

        public Builder errors(List<CrossBorderFieldError> value) {
            this.errors = value;
            return this;
        }

        public CrossBorderReportExportCreateResponse build() {
            return new CrossBorderReportExportCreateResponse(exportId, status, errors);
        }
    }
}
