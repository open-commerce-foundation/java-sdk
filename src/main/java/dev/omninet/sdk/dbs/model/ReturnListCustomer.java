package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnListCustomer {

    @JsonProperty("name")
    private final String name;
    @JsonProperty("phone")
    private final String phone;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnListCustomer(@JsonProperty("name") String name,
            @JsonProperty("phone") String phone) {
        this.name = name;
        this.phone = phone;
    }

    public String name() {
        return this.name;
    }

    public String phone() {
        return this.phone;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnListCustomer)) {
            return false;
        }
        ReturnListCustomer other = (ReturnListCustomer) obj;
        return java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.phone, other.phone);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.name, this.phone);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnListCustomer[")
                .append("name=").append(this.name)
                .append(", phone=").append(this.phone)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String name;
        private String phone;

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder phone(String value) {
            this.phone = value;
            return this;
        }

        public ReturnListCustomer build() {
            return new ReturnListCustomer(name, phone);
        }
    }
}
