package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnMoney {

    @JsonProperty("value")
    private final Long value;
    @JsonProperty("currency_code")
    private final CommonCurrency currencyCode;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnMoney(@JsonProperty("value") Long value,
            @JsonProperty("currency_code") CommonCurrency currencyCode) {
        this.value = value;
        this.currencyCode = currencyCode;
    }

    public Long value() {
        return this.value;
    }

    public CommonCurrency currencyCode() {
        return this.currencyCode;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnMoney)) {
            return false;
        }
        ReturnMoney other = (ReturnMoney) obj;
        return java.util.Objects.equals(this.value, other.value)
                && java.util.Objects.equals(this.currencyCode, other.currencyCode);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.value, this.currencyCode);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnMoney[")
                .append("value=").append(this.value)
                .append(", currencyCode=").append(this.currencyCode)
                .append(']').toString();
    }

    public void validate() {
        if (value == null) {
            throw new IllegalArgumentException("ReturnMoney.value is required");
        }

        if (currencyCode == null) {
            throw new IllegalArgumentException("ReturnMoney.currencyCode is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long value;
        private CommonCurrency currencyCode;

        public Builder value(Long value) {
            this.value = value;
            return this;
        }

        public Builder currencyCode(CommonCurrency value) {
            this.currencyCode = value;
            return this;
        }

        public ReturnMoney build() {
            return new ReturnMoney(value, currencyCode);
        }
    }
}
