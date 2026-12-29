package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnMerchantComment {

    @JsonProperty("code")
    private final ReturnRejectCode code;
    @JsonProperty("description")
    private final String description;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnMerchantComment(@JsonProperty("code") ReturnRejectCode code,
            @JsonProperty("description") String description) {
        this.code = code;
        this.description = description;
    }

    public ReturnRejectCode code() {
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
        if (!(obj instanceof ReturnMerchantComment)) {
            return false;
        }
        ReturnMerchantComment other = (ReturnMerchantComment) obj;
        return java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.description, other.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.code, this.description);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnMerchantComment[")
                .append("code=").append(this.code)
                .append(", description=").append(this.description)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ReturnRejectCode code;
        private String description;

        public Builder code(ReturnRejectCode value) {
            this.code = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public ReturnMerchantComment build() {
            return new ReturnMerchantComment(code, description);
        }
    }
}
