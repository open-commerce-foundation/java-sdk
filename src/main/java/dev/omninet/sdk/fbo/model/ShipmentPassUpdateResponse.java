package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentPassUpdateResponse {

    @JsonProperty("processed")
    private final Integer processed;
    @JsonProperty("updated")
    private final List<ShipmentPassUpdateResult> updated;
    @JsonProperty("errors")
    private final List<ShipmentPassUpdateBatchError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentPassUpdateResponse(@JsonProperty("processed") Integer processed,
            @JsonProperty("updated") List<ShipmentPassUpdateResult> updated,
            @JsonProperty("errors") List<ShipmentPassUpdateBatchError> errors) {
        this.processed = processed;
        this.updated = updated;
        this.errors = errors;
    }

    public Integer processed() {
        return this.processed;
    }

    public List<ShipmentPassUpdateResult> updated() {
        return this.updated;
    }

    public List<ShipmentPassUpdateBatchError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentPassUpdateResponse)) {
            return false;
        }
        ShipmentPassUpdateResponse other = (ShipmentPassUpdateResponse) obj;
        return java.util.Objects.equals(this.processed, other.processed)
                && java.util.Objects.equals(this.updated, other.updated)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.processed, this.updated, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentPassUpdateResponse[")
                .append("processed=").append(this.processed)
                .append(", updated=").append(this.updated)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (processed == null) {
            throw new IllegalArgumentException("ShipmentPassUpdateResponse.processed is required");
        }

        if (updated == null) {
            throw new IllegalArgumentException("ShipmentPassUpdateResponse.updated is required");
        }
        if (updated != null) {
            for (var item2 : updated) {
                if (item2 != null) {
                    item2.validate();
                }
            }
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

        private Integer processed;
        private List<ShipmentPassUpdateResult> updated;
        private List<ShipmentPassUpdateBatchError> errors;

        public Builder processed(Integer value) {
            this.processed = value;
            return this;
        }

        public Builder updated(List<ShipmentPassUpdateResult> value) {
            this.updated = value;
            return this;
        }

        public Builder errors(List<ShipmentPassUpdateBatchError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentPassUpdateResponse build() {
            return new ShipmentPassUpdateResponse(processed, updated, errors);
        }
    }
}
