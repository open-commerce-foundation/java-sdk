package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DbsTrackingFieldError {

    @JsonProperty("field")
    private final String field;
    @JsonProperty("code")
    private final DbsTrackingValidationErrorCode code;
    @JsonProperty("message")
    private final String message;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DbsTrackingFieldError(@JsonProperty("field") String field,
            @JsonProperty("code") DbsTrackingValidationErrorCode code,
            @JsonProperty("message") String message) {
        this.field = field;
        this.code = code;
        this.message = message;
    }

    public String field() {
        return this.field;
    }

    public DbsTrackingValidationErrorCode code() {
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
        if (!(obj instanceof DbsTrackingFieldError)) {
            return false;
        }
        DbsTrackingFieldError other = (DbsTrackingFieldError) obj;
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
        return new StringBuilder("DbsTrackingFieldError[")
                .append("field=").append(this.field)
                .append(", code=").append(this.code)
                .append(", message=").append(this.message)
                .append(']').toString();
    }

    public void validate() {
        if (field == null) {
            throw new IllegalArgumentException("DbsTrackingFieldError.field is required");
        }

        if (code == null) {
            throw new IllegalArgumentException("DbsTrackingFieldError.code is required");
        }

        if (message == null) {
            throw new IllegalArgumentException("DbsTrackingFieldError.message is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String field;
        private DbsTrackingValidationErrorCode code;
        private String message;

        public Builder field(String value) {
            this.field = value;
            return this;
        }

        public Builder code(DbsTrackingValidationErrorCode value) {
            this.code = value;
            return this;
        }

        public Builder message(String value) {
            this.message = value;
            return this;
        }

        public DbsTrackingFieldError build() {
            return new DbsTrackingFieldError(field, code, message);
        }
    }
}
