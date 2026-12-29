package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderSender {

    @JsonProperty("name")
    private final String name;
    @JsonProperty("address_tail")
    private final String addressTail;
    @JsonProperty("country_code")
    private final String countryCode;
    @JsonProperty("phone")
    private final String phone;
    @JsonProperty("email")
    private final String email;
    @JsonProperty("tax_number")
    private final String taxNumber;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderSender(@JsonProperty("name") String name,
            @JsonProperty("address_tail") String addressTail,
            @JsonProperty("country_code") String countryCode,
            @JsonProperty("phone") String phone,
            @JsonProperty("email") String email,
            @JsonProperty("tax_number") String taxNumber) {
        this.name = name;
        this.addressTail = addressTail;
        this.countryCode = countryCode;
        this.phone = phone;
        this.email = email;
        this.taxNumber = taxNumber;
    }

    public String name() {
        return this.name;
    }

    public String addressTail() {
        return this.addressTail;
    }

    public String countryCode() {
        return this.countryCode;
    }

    public String phone() {
        return this.phone;
    }

    public String email() {
        return this.email;
    }

    public String taxNumber() {
        return this.taxNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderSender)) {
            return false;
        }
        CrossBorderSender other = (CrossBorderSender) obj;
        return java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.addressTail, other.addressTail)
                && java.util.Objects.equals(this.countryCode, other.countryCode)
                && java.util.Objects.equals(this.phone, other.phone)
                && java.util.Objects.equals(this.email, other.email)
                && java.util.Objects.equals(this.taxNumber, other.taxNumber);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.name, this.addressTail, this.countryCode, this.phone, this.email,
                this.taxNumber);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderSender[")
                .append("name=").append(this.name)
                .append(", addressTail=").append(this.addressTail)
                .append(", countryCode=").append(this.countryCode)
                .append(", phone=").append(this.phone)
                .append(", email=").append(this.email)
                .append(", taxNumber=").append(this.taxNumber)
                .append(']').toString();
    }

    public void validate() {
        if (name == null) {
            throw new IllegalArgumentException("CrossBorderSender.name is required");
        }

        if (addressTail == null) {
            throw new IllegalArgumentException("CrossBorderSender.addressTail is required");
        }

        if (countryCode == null) {
            throw new IllegalArgumentException("CrossBorderSender.countryCode is required");
        }
        if (countryCode != null && countryCode.codePointCount(0, countryCode.length()) < 2) {
            throw new IllegalArgumentException("countryCode minLength 2");
        }
        if (countryCode != null && countryCode.codePointCount(0, countryCode.length()) > 2) {
            throw new IllegalArgumentException("countryCode maxLength 2");
        }

        if (phone == null) {
            throw new IllegalArgumentException("CrossBorderSender.phone is required");
        }

        if (email == null) {
            throw new IllegalArgumentException("CrossBorderSender.email is required");
        }

        if (taxNumber == null) {
            throw new IllegalArgumentException("CrossBorderSender.taxNumber is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String name;
        private String addressTail;
        private String countryCode;
        private String phone;
        private String email;
        private String taxNumber;

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder addressTail(String value) {
            this.addressTail = value;
            return this;
        }

        public Builder countryCode(String value) {
            this.countryCode = value;
            return this;
        }

        public Builder phone(String value) {
            this.phone = value;
            return this;
        }

        public Builder email(String value) {
            this.email = value;
            return this;
        }

        public Builder taxNumber(String value) {
            this.taxNumber = value;
            return this;
        }

        public CrossBorderSender build() {
            return new CrossBorderSender(name, addressTail, countryCode, phone, email, taxNumber);
        }
    }
}
