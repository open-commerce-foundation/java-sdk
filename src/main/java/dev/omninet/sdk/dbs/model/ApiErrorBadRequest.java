package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ApiErrorBadRequest {

    @JsonProperty("error_type")
    private final ApiErrorBadRequestErrorTypeValue errorType;
    @JsonProperty("code")
    private final ApiErrorBadRequestCodeValue code;
    @JsonProperty("message")
    private final String message;
    @JsonProperty("details")
    private final Map<String, String> details;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ApiErrorBadRequest(@JsonProperty("error_type") ApiErrorBadRequestErrorTypeValue errorType,
            @JsonProperty("code") ApiErrorBadRequestCodeValue code,
            @JsonProperty("message") String message,
            @JsonProperty("details") Map<String, String> details) {
        this.errorType = errorType;
        this.code = code;
        this.message = message;
        this.details = details;
    }

    public ApiErrorBadRequestErrorTypeValue errorType() {
        return this.errorType;
    }

    public ApiErrorBadRequestCodeValue code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public Map<String, String> details() {
        return this.details;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApiErrorBadRequest)) {
            return false;
        }
        ApiErrorBadRequest other = (ApiErrorBadRequest) obj;
        return java.util.Objects.equals(this.errorType, other.errorType)
                && java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.message, other.message)
                && java.util.Objects.equals(this.details, other.details);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.errorType, this.code, this.message, this.details);
    }

    @Override
    public String toString() {
        return new StringBuilder("ApiErrorBadRequest[")
                .append("errorType=").append(this.errorType)
                .append(", code=").append(this.code)
                .append(", message=").append(this.message)
                .append(", details=").append(this.details)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ApiErrorBadRequestErrorTypeValue errorType;
        private ApiErrorBadRequestCodeValue code;
        private String message;
        private Map<String, String> details;

        public Builder errorType(ApiErrorBadRequestErrorTypeValue value) {
            this.errorType = value;
            return this;
        }

        public Builder code(ApiErrorBadRequestCodeValue value) {
            this.code = value;
            return this;
        }

        public Builder message(String value) {
            this.message = value;
            return this;
        }

        public Builder details(Map<String, String> value) {
            this.details = value;
            return this;
        }

        public ApiErrorBadRequest build() {
            return new ApiErrorBadRequest(errorType, code, message, details);
        }
    }
}
