package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderCustomer {

    @JsonProperty("customer_id")
    private final Long customerId;
    @JsonProperty("first_name")
    private final String firstName;
    @JsonProperty("last_name")
    private final String lastName;
    @JsonProperty("middle_name")
    private final String middleName;
    @JsonProperty("phone")
    private final String phone;
    @JsonProperty("email")
    private final String email;
    @JsonProperty("inn")
    private final String inn;
    @JsonProperty("identity_document")
    private final CrossBorderIdentityDocument identityDocument;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderCustomer(@JsonProperty("customer_id") Long customerId,
            @JsonProperty("first_name") String firstName,
            @JsonProperty("last_name") String lastName,
            @JsonProperty("middle_name") String middleName,
            @JsonProperty("phone") String phone,
            @JsonProperty("email") String email,
            @JsonProperty("inn") String inn,
            @JsonProperty("identity_document") CrossBorderIdentityDocument identityDocument) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.phone = phone;
        this.email = email;
        this.inn = inn;
        this.identityDocument = identityDocument;
    }

    public Long customerId() {
        return this.customerId;
    }

    public String firstName() {
        return this.firstName;
    }

    public String lastName() {
        return this.lastName;
    }

    public String middleName() {
        return this.middleName;
    }

    public String phone() {
        return this.phone;
    }

    public String email() {
        return this.email;
    }

    public String inn() {
        return this.inn;
    }

    public CrossBorderIdentityDocument identityDocument() {
        return this.identityDocument;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderCustomer)) {
            return false;
        }
        CrossBorderCustomer other = (CrossBorderCustomer) obj;
        return java.util.Objects.equals(this.customerId, other.customerId)
                && java.util.Objects.equals(this.firstName, other.firstName)
                && java.util.Objects.equals(this.lastName, other.lastName)
                && java.util.Objects.equals(this.middleName, other.middleName)
                && java.util.Objects.equals(this.phone, other.phone)
                && java.util.Objects.equals(this.email, other.email)
                && java.util.Objects.equals(this.inn, other.inn)
                && java.util.Objects.equals(this.identityDocument, other.identityDocument);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.customerId, this.firstName, this.lastName, this.middleName,
                this.phone, this.email, this.inn, this.identityDocument);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderCustomer[")
                .append("customerId=").append(this.customerId)
                .append(", firstName=").append(this.firstName)
                .append(", lastName=").append(this.lastName)
                .append(", middleName=").append(this.middleName)
                .append(", phone=").append(this.phone)
                .append(", email=").append(this.email)
                .append(", inn=").append(this.inn)
                .append(", identityDocument=").append(this.identityDocument)
                .append(']').toString();
    }

    public void validate() {
        if (customerId == null) {
            throw new IllegalArgumentException("CrossBorderCustomer.customerId is required");
        }

        if (identityDocument == null) {
            throw new IllegalArgumentException("CrossBorderCustomer.identityDocument is required");
        }
        if (identityDocument != null) {
            identityDocument.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long customerId;
        private String firstName;
        private String lastName;
        private String middleName;
        private String phone;
        private String email;
        private String inn;
        private CrossBorderIdentityDocument identityDocument;

        public Builder customerId(Long value) {
            this.customerId = value;
            return this;
        }

        public Builder firstName(String value) {
            this.firstName = value;
            return this;
        }

        public Builder lastName(String value) {
            this.lastName = value;
            return this;
        }

        public Builder middleName(String value) {
            this.middleName = value;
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

        public Builder inn(String value) {
            this.inn = value;
            return this;
        }

        public Builder identityDocument(CrossBorderIdentityDocument value) {
            this.identityDocument = value;
            return this;
        }

        public CrossBorderCustomer build() {
            return new CrossBorderCustomer(customerId, firstName, lastName, middleName, phone, email, inn,
                    identityDocument);
        }
    }
}
