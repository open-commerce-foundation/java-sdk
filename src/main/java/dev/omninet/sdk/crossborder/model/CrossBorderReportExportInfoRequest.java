package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderReportExportInfoRequest {

    @JsonProperty("export_id")
    private final String exportId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderReportExportInfoRequest(@JsonProperty("export_id") String exportId) {
        this.exportId = exportId;
    }

    public String exportId() {
        return this.exportId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderReportExportInfoRequest)) {
            return false;
        }
        CrossBorderReportExportInfoRequest other = (CrossBorderReportExportInfoRequest) obj;
        return java.util.Objects.equals(this.exportId, other.exportId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.exportId);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderReportExportInfoRequest[")
                .append("exportId=").append(this.exportId)
                .append(']').toString();
    }

    public void validate() {
        if (exportId == null) {
            throw new IllegalArgumentException("CrossBorderReportExportInfoRequest.exportId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String exportId;

        public Builder exportId(String value) {
            this.exportId = value;
            return this;
        }

        public CrossBorderReportExportInfoRequest build() {
            return new CrossBorderReportExportInfoRequest(exportId);
        }
    }
}
