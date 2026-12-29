package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonCreateFieldError {

    @JsonProperty("field")
    private final String field;
    @JsonProperty("code")
    private final PolygonCreateValidationErrorCode code;
    @JsonProperty("message")
    private final String message;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonCreateFieldError(@JsonProperty("field") String field,
            @JsonProperty("code") PolygonCreateValidationErrorCode code,
            @JsonProperty("message") String message) {
        this.field = field;
        this.code = code;
        this.message = message;
    }

    public String field() {
        return this.field;
    }

    public PolygonCreateValidationErrorCode code() {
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
        if (!(obj instanceof PolygonCreateFieldError)) {
            return false;
        }
        PolygonCreateFieldError other = (PolygonCreateFieldError) obj;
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
        return new StringBuilder("PolygonCreateFieldError[")
                .append("field=").append(this.field)
                .append(", code=").append(this.code)
                .append(", message=").append(this.message)
                .append(']').toString();
    }

    public void validate() {
        if (field == null) {
            throw new IllegalArgumentException("PolygonCreateFieldError.field is required");
        }

        if (code == null) {
            throw new IllegalArgumentException("PolygonCreateFieldError.code is required");
        }

        if (message == null) {
            throw new IllegalArgumentException("PolygonCreateFieldError.message is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String field;
        private PolygonCreateValidationErrorCode code;
        private String message;

        public Builder field(String value) {
            this.field = value;
            return this;
        }

        public Builder code(PolygonCreateValidationErrorCode value) {
            this.code = value;
            return this;
        }

        public Builder message(String value) {
            this.message = value;
            return this;
        }

        public PolygonCreateFieldError build() {
            return new PolygonCreateFieldError(field, code, message);
        }
    }
}
