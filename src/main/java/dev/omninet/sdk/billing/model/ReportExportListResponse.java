package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportExportListResponse {

    @JsonProperty("exports")
    private final List<ReportExportListItem> exports;
    @JsonProperty("next_cursor")
    private final String nextCursor;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportExportListResponse(@JsonProperty("exports") List<ReportExportListItem> exports,
            @JsonProperty("next_cursor") String nextCursor) {
        this.exports = exports;
        this.nextCursor = nextCursor;
    }

    public List<ReportExportListItem> exports() {
        return this.exports;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportExportListResponse)) {
            return false;
        }
        ReportExportListResponse other = (ReportExportListResponse) obj;
        return java.util.Objects.equals(this.exports, other.exports)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.exports, this.nextCursor);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReportExportListResponse[")
                .append("exports=").append(this.exports)
                .append(", nextCursor=").append(this.nextCursor)
                .append(']').toString();
    }

    public void validate() {
        if (exports != null) {
            for (var item2 : exports) {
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

        private List<ReportExportListItem> exports;
        private String nextCursor;

        public Builder exports(List<ReportExportListItem> value) {
            this.exports = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public ReportExportListResponse build() {
            return new ReportExportListResponse(exports, nextCursor);
        }
    }
}
