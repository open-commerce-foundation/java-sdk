package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class RpcStatus {

    @JsonProperty("code")
    private final Integer code;
    @JsonProperty("message")
    private final String message;
    @JsonProperty("details")
    private final List<ProtobufAny> details;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public RpcStatus(@JsonProperty("code") Integer code,
            @JsonProperty("message") String message,
            @JsonProperty("details") List<ProtobufAny> details) {
        this.code = code;
        this.message = message;
        this.details = details;
    }

    public Integer code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public List<ProtobufAny> details() {
        return this.details;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RpcStatus)) {
            return false;
        }
        RpcStatus other = (RpcStatus) obj;
        return java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.message, other.message)
                && java.util.Objects.equals(this.details, other.details);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.code, this.message, this.details);
    }

    @Override
    public String toString() {
        return new StringBuilder("RpcStatus[")
                .append("code=").append(this.code)
                .append(", message=").append(this.message)
                .append(", details=").append(this.details)
                .append(']').toString();
    }

    public void validate() {
        if (code == null) {
            throw new IllegalArgumentException("RpcStatus.code is required");
        }

        if (message == null) {
            throw new IllegalArgumentException("RpcStatus.message is required");
        }

        if (details == null) {
            throw new IllegalArgumentException("RpcStatus.details is required");
        }
        if (details != null) {
            for (var item2 : details) {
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

        private Integer code;
        private String message;
        private List<ProtobufAny> details;

        public Builder code(Integer value) {
            this.code = value;
            return this;
        }

        public Builder message(String value) {
            this.message = value;
            return this;
        }

        public Builder details(List<ProtobufAny> value) {
            this.details = value;
            return this;
        }

        public RpcStatus build() {
            return new RpcStatus(code, message, details);
        }
    }
}
