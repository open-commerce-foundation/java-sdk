package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class Payment {

    @JsonProperty("payment_order_number")
    private final String paymentOrderNumber;
    @JsonProperty("date")
    private final OffsetDateTime date;
    @JsonProperty("amount")
    private final Money amount;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public Payment(@JsonProperty("payment_order_number") String paymentOrderNumber,
            @JsonProperty("date") OffsetDateTime date,
            @JsonProperty("amount") Money amount) {
        this.paymentOrderNumber = paymentOrderNumber;
        this.date = date;
        this.amount = amount;
    }

    public String paymentOrderNumber() {
        return this.paymentOrderNumber;
    }

    public OffsetDateTime date() {
        return this.date;
    }

    public Money amount() {
        return this.amount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Payment)) {
            return false;
        }
        Payment other = (Payment) obj;
        return java.util.Objects.equals(this.paymentOrderNumber, other.paymentOrderNumber)
                && java.util.Objects.equals(this.date, other.date)
                && java.util.Objects.equals(this.amount, other.amount);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.paymentOrderNumber, this.date, this.amount);
    }

    @Override
    public String toString() {
        return new StringBuilder("Payment[")
                .append("paymentOrderNumber=").append(this.paymentOrderNumber)
                .append(", date=").append(this.date)
                .append(", amount=").append(this.amount)
                .append(']').toString();
    }

    public void validate() {
        if (paymentOrderNumber == null) {
            throw new IllegalArgumentException("Payment.paymentOrderNumber is required");
        }

        if (date == null) {
            throw new IllegalArgumentException("Payment.date is required");
        }

        if (amount == null) {
            throw new IllegalArgumentException("Payment.amount is required");
        }
        if (amount != null) {
            amount.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String paymentOrderNumber;
        private OffsetDateTime date;
        private Money amount;

        public Builder paymentOrderNumber(String value) {
            this.paymentOrderNumber = value;
            return this;
        }

        public Builder date(OffsetDateTime value) {
            this.date = value;
            return this;
        }

        public Builder amount(Money value) {
            this.amount = value;
            return this;
        }

        public Payment build() {
            return new Payment(paymentOrderNumber, date, amount);
        }
    }
}
