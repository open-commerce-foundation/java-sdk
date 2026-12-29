package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LegalEntitySigner {

    @JsonProperty("full_name")
    private final String fullName;
    @JsonProperty("phone")
    private final String phone;
    @JsonProperty("email")
    private final String email;
    @JsonProperty("position")
    private final String position;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LegalEntitySigner(@JsonProperty("full_name") String fullName,
            @JsonProperty("phone") String phone,
            @JsonProperty("email") String email,
            @JsonProperty("position") String position) {
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.position = position;
    }

    public String fullName() {
        return this.fullName;
    }

    public String phone() {
        return this.phone;
    }

    public String email() {
        return this.email;
    }

    public String position() {
        return this.position;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegalEntitySigner)) {
            return false;
        }
        LegalEntitySigner other = (LegalEntitySigner) obj;
        return java.util.Objects.equals(this.fullName, other.fullName)
                && java.util.Objects.equals(this.phone, other.phone)
                && java.util.Objects.equals(this.email, other.email)
                && java.util.Objects.equals(this.position, other.position);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.fullName, this.phone, this.email, this.position);
    }

    @Override
    public String toString() {
        return new StringBuilder("LegalEntitySigner[")
                .append("fullName=").append(this.fullName)
                .append(", phone=").append(this.phone)
                .append(", email=").append(this.email)
                .append(", position=").append(this.position)
                .append(']').toString();
    }

    public void validate() {
        if (fullName == null) {
            throw new IllegalArgumentException("LegalEntitySigner.fullName is required");
        }

        if (phone == null) {
            throw new IllegalArgumentException("LegalEntitySigner.phone is required");
        }

        if (email == null) {
            throw new IllegalArgumentException("LegalEntitySigner.email is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String fullName;
        private String phone;
        private String email;
        private String position;

        public Builder fullName(String value) {
            this.fullName = value;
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

        public Builder position(String value) {
            this.position = value;
            return this;
        }

        public LegalEntitySigner build() {
            return new LegalEntitySigner(fullName, phone, email, position);
        }
    }
}
