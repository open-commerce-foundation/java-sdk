package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportOperation {

    @JsonProperty("type")
    private final ReportOperationType type;
    @JsonProperty("id")
    private final String id;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportOperation(@JsonProperty("type") ReportOperationType type,
            @JsonProperty("id") String id) {
        this.type = type;
        this.id = id;
    }

    public ReportOperationType type() {
        return this.type;
    }

    public String id() {
        return this.id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportOperation)) {
            return false;
        }
        ReportOperation other = (ReportOperation) obj;
        return java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.id, other.id);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.type, this.id);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReportOperation[")
                .append("type=").append(this.type)
                .append(", id=").append(this.id)
                .append(']').toString();
    }

    public void validate() {
        if (type == null) {
            throw new IllegalArgumentException("ReportOperation.type is required");
        }

        if (id == null) {
            throw new IllegalArgumentException("ReportOperation.id is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ReportOperationType type;
        private String id;

        public Builder type(ReportOperationType value) {
            this.type = value;
            return this;
        }

        public Builder id(String value) {
            this.id = value;
            return this;
        }

        public ReportOperation build() {
            return new ReportOperation(type, id);
        }
    }
}
