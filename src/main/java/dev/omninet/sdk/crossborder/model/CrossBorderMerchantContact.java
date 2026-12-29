package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderMerchantContact {

    @JsonProperty("name")
    private final String name;
    @JsonProperty("phone")
    private final String phone;
    @JsonProperty("email")
    private final String email;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderMerchantContact(@JsonProperty("name") String name,
            @JsonProperty("phone") String phone,
            @JsonProperty("email") String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String name() {
        return this.name;
    }

    public String phone() {
        return this.phone;
    }

    public String email() {
        return this.email;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderMerchantContact)) {
            return false;
        }
        CrossBorderMerchantContact other = (CrossBorderMerchantContact) obj;
        return java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.phone, other.phone)
                && java.util.Objects.equals(this.email, other.email);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.name, this.phone, this.email);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderMerchantContact[")
                .append("name=").append(this.name)
                .append(", phone=").append(this.phone)
                .append(", email=").append(this.email)
                .append(']').toString();
    }

    public void validate() {
        if (phone == null) {
            throw new IllegalArgumentException("CrossBorderMerchantContact.phone is required");
        }

        if (email == null) {
            throw new IllegalArgumentException("CrossBorderMerchantContact.email is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String name;
        private String phone;
        private String email;

        public Builder name(String value) {
            this.name = value;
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

        public CrossBorderMerchantContact build() {
            return new CrossBorderMerchantContact(name, phone, email);
        }
    }
}
