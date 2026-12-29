package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderMerchantAddress {

    @JsonProperty("country_code")
    private final String countryCode;
    @JsonProperty("address_tail")
    private final String addressTail;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderMerchantAddress(@JsonProperty("country_code") String countryCode,
            @JsonProperty("address_tail") String addressTail) {
        this.countryCode = countryCode;
        this.addressTail = addressTail;
    }

    public String countryCode() {
        return this.countryCode;
    }

    public String addressTail() {
        return this.addressTail;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderMerchantAddress)) {
            return false;
        }
        CrossBorderMerchantAddress other = (CrossBorderMerchantAddress) obj;
        return java.util.Objects.equals(this.countryCode, other.countryCode)
                && java.util.Objects.equals(this.addressTail, other.addressTail);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.countryCode, this.addressTail);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderMerchantAddress[")
                .append("countryCode=").append(this.countryCode)
                .append(", addressTail=").append(this.addressTail)
                .append(']').toString();
    }

    public void validate() {
        if (countryCode == null) {
            throw new IllegalArgumentException("CrossBorderMerchantAddress.countryCode is required");
        }
        if (countryCode != null && countryCode.codePointCount(0, countryCode.length()) < 2) {
            throw new IllegalArgumentException("countryCode minLength 2");
        }
        if (countryCode != null && countryCode.codePointCount(0, countryCode.length()) > 2) {
            throw new IllegalArgumentException("countryCode maxLength 2");
        }

        if (addressTail == null) {
            throw new IllegalArgumentException("CrossBorderMerchantAddress.addressTail is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String countryCode;
        private String addressTail;

        public Builder countryCode(String value) {
            this.countryCode = value;
            return this;
        }

        public Builder addressTail(String value) {
            this.addressTail = value;
            return this;
        }

        public CrossBorderMerchantAddress build() {
            return new CrossBorderMerchantAddress(countryCode, addressTail);
        }
    }
}
