package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerCredentialsGetAlreadyIssuedError {

    @JsonProperty("error_type")
    private final PartnerCredentialsGetAlreadyIssuedErrorErrorTypeValue errorType;
    @JsonProperty("code")
    private final PartnerCredentialsGetAlreadyIssuedErrorCodeValue code;
    @JsonProperty("message")
    private final String message;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerCredentialsGetAlreadyIssuedError(
            @JsonProperty("error_type") PartnerCredentialsGetAlreadyIssuedErrorErrorTypeValue errorType,
            @JsonProperty("code") PartnerCredentialsGetAlreadyIssuedErrorCodeValue code,
            @JsonProperty("message") String message) {
        this.errorType = errorType;
        this.code = code;
        this.message = message;
    }

    public PartnerCredentialsGetAlreadyIssuedErrorErrorTypeValue errorType() {
        return this.errorType;
    }

    public PartnerCredentialsGetAlreadyIssuedErrorCodeValue code() {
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
        if (!(obj instanceof PartnerCredentialsGetAlreadyIssuedError)) {
            return false;
        }
        PartnerCredentialsGetAlreadyIssuedError other = (PartnerCredentialsGetAlreadyIssuedError) obj;
        return java.util.Objects.equals(this.errorType, other.errorType)
                && java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.message, other.message);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.errorType, this.code, this.message);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerCredentialsGetAlreadyIssuedError[")
                .append("errorType=").append(this.errorType)
                .append(", code=").append(this.code)
                .append(", message=").append(this.message)
                .append(']').toString();
    }

    public void validate() {
        if (errorType == null) {
            throw new IllegalArgumentException(
                    "PartnerCredentialsGetAlreadyIssuedError.errorType is required");
        }

        if (code == null) {
            throw new IllegalArgumentException("PartnerCredentialsGetAlreadyIssuedError.code is required");
        }

        if (message == null) {
            throw new IllegalArgumentException("PartnerCredentialsGetAlreadyIssuedError.message is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private PartnerCredentialsGetAlreadyIssuedErrorErrorTypeValue errorType;
        private PartnerCredentialsGetAlreadyIssuedErrorCodeValue code;
        private String message;

        public Builder errorType(PartnerCredentialsGetAlreadyIssuedErrorErrorTypeValue value) {
            this.errorType = value;
            return this;
        }

        public Builder code(PartnerCredentialsGetAlreadyIssuedErrorCodeValue value) {
            this.code = value;
            return this;
        }

        public Builder message(String value) {
            this.message = value;
            return this;
        }

        public PartnerCredentialsGetAlreadyIssuedError build() {
            return new PartnerCredentialsGetAlreadyIssuedError(errorType, code, message);
        }
    }
}
