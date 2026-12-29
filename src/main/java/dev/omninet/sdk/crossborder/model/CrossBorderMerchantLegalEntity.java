package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderMerchantLegalEntity {

    @JsonProperty("name")
    private final String name;
    @JsonProperty("name_local")
    private final String nameLocal;
    @JsonProperty("registration_country_code")
    private final String registrationCountryCode;
    @JsonProperty("tax_number")
    private final String taxNumber;
    @JsonProperty("address")
    private final CrossBorderMerchantAddress address;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderMerchantLegalEntity(@JsonProperty("name") String name,
            @JsonProperty("name_local") String nameLocal,
            @JsonProperty("registration_country_code") String registrationCountryCode,
            @JsonProperty("tax_number") String taxNumber,
            @JsonProperty("address") CrossBorderMerchantAddress address) {
        this.name = name;
        this.nameLocal = nameLocal;
        this.registrationCountryCode = registrationCountryCode;
        this.taxNumber = taxNumber;
        this.address = address;
    }

    public String name() {
        return this.name;
    }

    public String nameLocal() {
        return this.nameLocal;
    }

    public String registrationCountryCode() {
        return this.registrationCountryCode;
    }

    public String taxNumber() {
        return this.taxNumber;
    }

    public CrossBorderMerchantAddress address() {
        return this.address;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderMerchantLegalEntity)) {
            return false;
        }
        CrossBorderMerchantLegalEntity other = (CrossBorderMerchantLegalEntity) obj;
        return java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.nameLocal, other.nameLocal)
                && java.util.Objects.equals(this.registrationCountryCode, other.registrationCountryCode)
                && java.util.Objects.equals(this.taxNumber, other.taxNumber)
                && java.util.Objects.equals(this.address, other.address);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.name, this.nameLocal, this.registrationCountryCode, this.taxNumber,
                this.address);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderMerchantLegalEntity[")
                .append("name=").append(this.name)
                .append(", nameLocal=").append(this.nameLocal)
                .append(", registrationCountryCode=").append(this.registrationCountryCode)
                .append(", taxNumber=").append(this.taxNumber)
                .append(", address=").append(this.address)
                .append(']').toString();
    }

    public void validate() {
        if (name == null) {
            throw new IllegalArgumentException("CrossBorderMerchantLegalEntity.name is required");
        }

        if (registrationCountryCode == null) {
            throw new IllegalArgumentException(
                    "CrossBorderMerchantLegalEntity.registrationCountryCode is required");
        }
        if (registrationCountryCode != null
                && registrationCountryCode.codePointCount(0, registrationCountryCode.length()) < 2) {
            throw new IllegalArgumentException("registrationCountryCode minLength 2");
        }
        if (registrationCountryCode != null
                && registrationCountryCode.codePointCount(0, registrationCountryCode.length()) > 2) {
            throw new IllegalArgumentException("registrationCountryCode maxLength 2");
        }

        if (taxNumber == null) {
            throw new IllegalArgumentException("CrossBorderMerchantLegalEntity.taxNumber is required");
        }

        if (address != null) {
            address.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String name;
        private String nameLocal;
        private String registrationCountryCode;
        private String taxNumber;
        private CrossBorderMerchantAddress address;

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder nameLocal(String value) {
            this.nameLocal = value;
            return this;
        }

        public Builder registrationCountryCode(String value) {
            this.registrationCountryCode = value;
            return this;
        }

        public Builder taxNumber(String value) {
            this.taxNumber = value;
            return this;
        }

        public Builder address(CrossBorderMerchantAddress value) {
            this.address = value;
            return this;
        }

        public CrossBorderMerchantLegalEntity build() {
            return new CrossBorderMerchantLegalEntity(name, nameLocal, registrationCountryCode, taxNumber,
                    address);
        }
    }
}
