package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentCancelFieldError {

    @JsonProperty("field")
    private final String field;
    @JsonProperty("code")
    private final ShipmentCancelValidationErrorCode code;
    @JsonProperty("message")
    private final String message;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentCancelFieldError(@JsonProperty("field") String field,
            @JsonProperty("code") ShipmentCancelValidationErrorCode code,
            @JsonProperty("message") String message) {
        this.field = field;
        this.code = code;
        this.message = message;
    }

    public String field() {
        return this.field;
    }

    public ShipmentCancelValidationErrorCode code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentCancelFieldError)) {
            return false;
        }
        ShipmentCancelFieldError other = (ShipmentCancelFieldError) obj;
        return java.util.Objects.equals(this.field, other.field)
                && java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.message, other.message);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.field, this.code, this.message);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentCancelFieldError[")
                .append("field=").append(this.field)
                .append(", code=").append(this.code)
                .append(", message=").append(this.message)
                .append(']').toString();
    }

    public void validate() {
        if (field == null) {
            throw new IllegalArgumentException("ShipmentCancelFieldError.field is required");
        }

        if (code == null) {
            throw new IllegalArgumentException("ShipmentCancelFieldError.code is required");
        }

        if (message == null) {
            throw new IllegalArgumentException("ShipmentCancelFieldError.message is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String field;
        private ShipmentCancelValidationErrorCode code;
        private String message;

        public Builder field(String value) {
            this.field = value;
            return this;
        }

        public Builder code(ShipmentCancelValidationErrorCode value) {
            this.code = value;
            return this;
        }

        public Builder message(String value) {
            this.message = value;
            return this;
        }

        public ShipmentCancelFieldError build() {
            return new ShipmentCancelFieldError(field, code, message);
        }
    }
}
