package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnReasonInfo {

    @JsonProperty("code")
    private final ReturnReason code;
    @JsonProperty("description")
    private final String description;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnReasonInfo(@JsonProperty("code") ReturnReason code,
            @JsonProperty("description") String description) {
        this.code = code;
        this.description = description;
    }

    public ReturnReason code() {
        return this.code;
    }

    public String description() {
        return this.description;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnReasonInfo)) {
            return false;
        }
        ReturnReasonInfo other = (ReturnReasonInfo) obj;
        return java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.description, other.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.code, this.description);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnReasonInfo[")
                .append("code=").append(this.code)
                .append(", description=").append(this.description)
                .append(']').toString();
    }

    public void validate() {
        if (code == null) {
            throw new IllegalArgumentException("ReturnReasonInfo.code is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ReturnReason code;
        private String description;

        public Builder code(ReturnReason value) {
            this.code = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public ReturnReasonInfo build() {
            return new ReturnReasonInfo(code, description);
        }
    }
}
