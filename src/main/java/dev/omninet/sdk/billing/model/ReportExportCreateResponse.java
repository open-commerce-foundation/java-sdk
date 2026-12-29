package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportExportCreateResponse {

    @JsonProperty("export_id")
    private final String exportId;
    @JsonProperty("status")
    private final ReportExportStatus status;
    @JsonProperty("file")
    private final ReportExportFile file;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportExportCreateResponse(@JsonProperty("export_id") String exportId,
            @JsonProperty("status") ReportExportStatus status,
            @JsonProperty("file") ReportExportFile file) {
        this.exportId = exportId;
        this.status = status;
        this.file = file;
    }

    public String exportId() {
        return this.exportId;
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
        if (!(obj instanceof ReportExportCreateResponse)) {
            return false;
        }
        ReportExportCreateResponse other = (ReportExportCreateResponse) obj;
        return java.util.Objects.equals(this.exportId, other.exportId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.file, other.file);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.exportId, this.status, this.file);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReportExportCreateResponse[")
                .append("exportId=").append(this.exportId)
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
        private ReportExportStatus status;
        private ReportExportFile file;

        public Builder exportId(String value) {
            this.exportId = value;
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

        public ReportExportCreateResponse build() {
            return new ReportExportCreateResponse(exportId, status, file);
        }
    }
}
