package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ApiError {

    @JsonProperty("error_type")
    private final ApiErrorErrorTypeValue errorType;
    @JsonProperty("code")
    private final String code;
    @JsonProperty("message")
    private final String message;
    @JsonProperty("details")
    private final Map<String, String> details;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ApiError(@JsonProperty("error_type") ApiErrorErrorTypeValue errorType,
            @JsonProperty("code") String code,
            @JsonProperty("message") String message,
            @JsonProperty("details") Map<String, String> details) {
        this.errorType = errorType;
        this.code = code;
        this.message = message;
        this.details = details;
    }

    public ApiErrorErrorTypeValue errorType() {
        return this.errorType;
    }

    public String code() {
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
        if (!(obj instanceof ApiError)) {
            return false;
        }
        ApiError other = (ApiError) obj;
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
        return new StringBuilder("ApiError[")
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

        private ApiErrorErrorTypeValue errorType;
        private String code;
        private String message;
        private Map<String, String> details;

        public Builder errorType(ApiErrorErrorTypeValue value) {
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

        public Builder details(Map<String, String> value) {
            this.details = value;
            return this;
        }

        public ApiError build() {
            return new ApiError(errorType, code, message, details);
        }
    }
}
