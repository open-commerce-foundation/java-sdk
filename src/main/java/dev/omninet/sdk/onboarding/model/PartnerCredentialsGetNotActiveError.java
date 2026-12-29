package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerCredentialsGetNotActiveError {

    @JsonProperty("error_type")
    private final PartnerCredentialsGetNotActiveErrorErrorTypeValue errorType;
    @JsonProperty("code")
    private final String code;
    @JsonProperty("message")
    private final String message;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerCredentialsGetNotActiveError(
            @JsonProperty("error_type") PartnerCredentialsGetNotActiveErrorErrorTypeValue errorType,
            @JsonProperty("code") String code,
            @JsonProperty("message") String message) {
        this.errorType = errorType;
        this.code = code;
        this.message = message;
    }

    public PartnerCredentialsGetNotActiveErrorErrorTypeValue errorType() {
        return this.errorType;
    }

    public String code() {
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
        if (!(obj instanceof PartnerCredentialsGetNotActiveError)) {
            return false;
        }
        PartnerCredentialsGetNotActiveError other = (PartnerCredentialsGetNotActiveError) obj;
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
        return new StringBuilder("PartnerCredentialsGetNotActiveError[")
                .append("errorType=").append(this.errorType)
                .append(", code=").append(this.code)
                .append(", message=").append(this.message)
                .append(']').toString();
    }

    public void validate() {
        if (errorType == null) {
            throw new IllegalArgumentException("PartnerCredentialsGetNotActiveError.errorType is required");
        }

        if (code == null) {
            throw new IllegalArgumentException("PartnerCredentialsGetNotActiveError.code is required");
        }

        if (message == null) {
            throw new IllegalArgumentException("PartnerCredentialsGetNotActiveError.message is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private PartnerCredentialsGetNotActiveErrorErrorTypeValue errorType;
        private String code;
        private String message;

        public Builder errorType(PartnerCredentialsGetNotActiveErrorErrorTypeValue value) {
            this.errorType = value;
            return this;
        }

        public Builder code(String value) {
            this.code = value;
            return this;
        }

        public Builder message(String value) {
            this.message = value;
            return this;
        }

        public PartnerCredentialsGetNotActiveError build() {
            return new PartnerCredentialsGetNotActiveError(errorType, code, message);
        }
    }
}
