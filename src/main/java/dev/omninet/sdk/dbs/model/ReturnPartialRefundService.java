package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnPartialRefundService {

    @JsonProperty("code")
    private final String code;
    @JsonProperty("amount")
    private final Long amount;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnPartialRefundService(@JsonProperty("code") String code,
            @JsonProperty("amount") Long amount) {
        this.code = code;
        this.amount = amount;
    }

    public String code() {
        return this.code;
    }

    public Long amount() {
        return this.amount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnPartialRefundService)) {
            return false;
        }
        ReturnPartialRefundService other = (ReturnPartialRefundService) obj;
        return java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.amount, other.amount);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.code, this.amount);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnPartialRefundService[")
                .append("code=").append(this.code)
                .append(", amount=").append(this.amount)
                .append(']').toString();
    }

    public void validate() {
        if (code == null) {
            throw new IllegalArgumentException("ReturnPartialRefundService.code is required");
        }

        if (amount == null) {
            throw new IllegalArgumentException("ReturnPartialRefundService.amount is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String code;
        private Long amount;

        public Builder code(String value) {
            this.code = value;
            return this;
        }

        public Builder amount(Long value) {
            this.amount = value;
            return this;
        }

        public ReturnPartialRefundService build() {
            return new ReturnPartialRefundService(code, amount);
        }
    }
}
