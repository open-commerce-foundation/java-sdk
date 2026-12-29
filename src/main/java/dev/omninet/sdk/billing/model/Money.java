package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class Money {

    @JsonProperty("value")
    private final Long value;
    @JsonProperty("currency_code")
    private final String currencyCode;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public Money(@JsonProperty("value") Long value,
            @JsonProperty("currency_code") String currencyCode) {
        this.value = value;
        this.currencyCode = currencyCode;
    }

    public Long value() {
        return this.value;
    }

    public String currencyCode() {
        return this.currencyCode;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Money)) {
            return false;
        }
        Money other = (Money) obj;
        return java.util.Objects.equals(this.value, other.value)
                && java.util.Objects.equals(this.currencyCode, other.currencyCode);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.value, this.currencyCode);
    }

    @Override
    public String toString() {
        return new StringBuilder("Money[")
                .append("value=").append(this.value)
                .append(", currencyCode=").append(this.currencyCode)
                .append(']').toString();
    }

    public void validate() {
        if (value == null) {
            throw new IllegalArgumentException("Money.value is required");
        }

        if (currencyCode == null) {
            throw new IllegalArgumentException("Money.currencyCode is required");
        }
        if (currencyCode != null && currencyCode.codePointCount(0, currencyCode.length()) < 3) {
            throw new IllegalArgumentException("currencyCode minLength 3");
        }
        if (currencyCode != null && currencyCode.codePointCount(0, currencyCode.length()) > 3) {
            throw new IllegalArgumentException("currencyCode maxLength 3");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long value;
        private String currencyCode;

        public Builder value(Long value) {
            this.value = value;
            return this;
        }

        public Builder currencyCode(String value) {
            this.currencyCode = value;
            return this;
        }

        public Money build() {
            return new Money(value, currencyCode);
        }
    }
}
