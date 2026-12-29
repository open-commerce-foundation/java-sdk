package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsRevokeError {

    @JsonProperty("code")
    private final BrandsRevokeErrorCodeValue code;
    @JsonProperty("message")
    private final String message;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsRevokeError(@JsonProperty("code") BrandsRevokeErrorCodeValue code,
            @JsonProperty("message") String message) {
        this.code = code;
        this.message = message;
    }

    public BrandsRevokeErrorCodeValue code() {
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
        if (!(obj instanceof BrandsRevokeError)) {
            return false;
        }
        BrandsRevokeError other = (BrandsRevokeError) obj;
        return java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.message, other.message);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.code, this.message);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsRevokeError[")
                .append("code=").append(this.code)
                .append(", message=").append(this.message)
                .append(']').toString();
    }

    public void validate() {
        if (code == null) {
            throw new IllegalArgumentException("BrandsRevokeError.code is required");
        }

        if (message == null) {
            throw new IllegalArgumentException("BrandsRevokeError.message is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private BrandsRevokeErrorCodeValue code;
        private String message;

        public Builder code(BrandsRevokeErrorCodeValue value) {
            this.code = value;
            return this;
        }

        public Builder message(String value) {
            this.message = value;
            return this;
        }

        public BrandsRevokeError build() {
            return new BrandsRevokeError(code, message);
        }
    }
}
