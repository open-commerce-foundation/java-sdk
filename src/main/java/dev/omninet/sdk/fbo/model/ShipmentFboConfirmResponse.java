package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboConfirmResponse {

    @JsonProperty("processed")
    private final Integer processed;
    @JsonProperty("errors")
    private final List<ShipmentConfirmBatchError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboConfirmResponse(@JsonProperty("processed") Integer processed,
            @JsonProperty("errors") List<ShipmentConfirmBatchError> errors) {
        this.processed = processed;
        this.errors = errors;
    }

    public Integer processed() {
        return this.processed;
    }

    public List<ShipmentConfirmBatchError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboConfirmResponse)) {
            return false;
        }
        ShipmentFboConfirmResponse other = (ShipmentFboConfirmResponse) obj;
        return java.util.Objects.equals(this.processed, other.processed)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.processed, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboConfirmResponse[")
                .append("processed=").append(this.processed)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (processed == null) {
            throw new IllegalArgumentException("ShipmentFboConfirmResponse.processed is required");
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
        private List<ShipmentConfirmBatchError> errors;

        public Builder processed(Integer value) {
            this.processed = value;
            return this;
        }

        public Builder errors(List<ShipmentConfirmBatchError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentFboConfirmResponse build() {
            return new ShipmentFboConfirmResponse(processed, errors);
        }
    }
}
