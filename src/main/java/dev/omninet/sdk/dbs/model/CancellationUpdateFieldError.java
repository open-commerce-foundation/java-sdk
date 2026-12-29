package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CancellationUpdateFieldError {

    @JsonProperty("field")
    private final String field;
    @JsonProperty("code")
    private final CancellationUpdateValidationErrorCode code;
    @JsonProperty("message")
    private final String message;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CancellationUpdateFieldError(@JsonProperty("field") String field,
            @JsonProperty("code") CancellationUpdateValidationErrorCode code,
            @JsonProperty("message") String message) {
        this.field = field;
        this.code = code;
        this.message = message;
    }

    public String field() {
        return this.field;
    }

    public CancellationUpdateValidationErrorCode code() {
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
        if (!(obj instanceof CancellationUpdateFieldError)) {
            return false;
        }
        CancellationUpdateFieldError other = (CancellationUpdateFieldError) obj;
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
        return new StringBuilder("CancellationUpdateFieldError[")
                .append("field=").append(this.field)
                .append(", code=").append(this.code)
                .append(", message=").append(this.message)
                .append(']').toString();
    }

    public void validate() {
        if (field == null) {
            throw new IllegalArgumentException("CancellationUpdateFieldError.field is required");
        }

        if (code == null) {
            throw new IllegalArgumentException("CancellationUpdateFieldError.code is required");
        }

        if (message == null) {
            throw new IllegalArgumentException("CancellationUpdateFieldError.message is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String field;
        private CancellationUpdateValidationErrorCode code;
        private String message;

        public Builder field(String value) {
            this.field = value;
            return this;
        }

        public Builder code(CancellationUpdateValidationErrorCode value) {
            this.code = value;
            return this;
        }

        public Builder message(String value) {
            this.message = value;
            return this;
        }

        public CancellationUpdateFieldError build() {
            return new CancellationUpdateFieldError(field, code, message);
        }
    }
}
