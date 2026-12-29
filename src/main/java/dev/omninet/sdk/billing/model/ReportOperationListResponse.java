package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportOperationListResponse {

    @JsonProperty("operations")
    private final List<ReportOperation> operations;
    @JsonProperty("next_cursor")
    private final String nextCursor;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportOperationListResponse(@JsonProperty("operations") List<ReportOperation> operations,
            @JsonProperty("next_cursor") String nextCursor) {
        this.operations = operations;
        this.nextCursor = nextCursor;
    }

    public List<ReportOperation> operations() {
        return this.operations;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportOperationListResponse)) {
            return false;
        }
        ReportOperationListResponse other = (ReportOperationListResponse) obj;
        return java.util.Objects.equals(this.operations, other.operations)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.operations, this.nextCursor);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReportOperationListResponse[")
                .append("operations=").append(this.operations)
                .append(", nextCursor=").append(this.nextCursor)
                .append(']').toString();
    }

    public void validate() {
        if (operations == null) {
            throw new IllegalArgumentException("ReportOperationListResponse.operations is required");
        }
        if (operations != null) {
            for (var item2 : operations) {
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

        private List<ReportOperation> operations;
        private String nextCursor;

        public Builder operations(List<ReportOperation> value) {
            this.operations = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public ReportOperationListResponse build() {
            return new ReportOperationListResponse(operations, nextCursor);
        }
    }
}
