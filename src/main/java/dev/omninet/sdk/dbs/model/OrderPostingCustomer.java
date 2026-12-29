package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderPostingCustomer {

    @JsonProperty("customer_id")
    private final Long customerId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("phone")
    private final String phone;
    @JsonProperty("email")
    private final String email;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderPostingCustomer(@JsonProperty("customer_id") Long customerId,
            @JsonProperty("name") String name,
            @JsonProperty("phone") String phone,
            @JsonProperty("email") String email) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public Long customerId() {
        return this.customerId;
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
        if (!(obj instanceof OrderPostingCustomer)) {
            return false;
        }
        OrderPostingCustomer other = (OrderPostingCustomer) obj;
        return java.util.Objects.equals(this.customerId, other.customerId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.phone, other.phone)
                && java.util.Objects.equals(this.email, other.email);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.customerId, this.name, this.phone, this.email);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderPostingCustomer[")
                .append("customerId=").append(this.customerId)
                .append(", name=").append(this.name)
                .append(", phone=").append(this.phone)
                .append(", email=").append(this.email)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long customerId;
        private String name;
        private String phone;
        private String email;

        public Builder customerId(Long value) {
            this.customerId = value;
            return this;
        }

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

        public OrderPostingCustomer build() {
            return new OrderPostingCustomer(customerId, name, phone, email);
        }
    }
}
