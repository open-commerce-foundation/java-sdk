package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BalanceSales {

    @JsonProperty("amount")
    private final Money amount;
    @JsonProperty("fee")
    private final Money fee;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BalanceSales(@JsonProperty("amount") Money amount,
            @JsonProperty("fee") Money fee) {
        this.amount = amount;
        this.fee = fee;
    }

    public Money amount() {
        return this.amount;
    }

    public Money fee() {
        return this.fee;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BalanceSales)) {
            return false;
        }
        BalanceSales other = (BalanceSales) obj;
        return java.util.Objects.equals(this.amount, other.amount)
                && java.util.Objects.equals(this.fee, other.fee);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.amount, this.fee);
    }

    @Override
    public String toString() {
        return new StringBuilder("BalanceSales[")
                .append("amount=").append(this.amount)
                .append(", fee=").append(this.fee)
                .append(']').toString();
    }

    public void validate() {
        if (amount == null) {
            throw new IllegalArgumentException("BalanceSales.amount is required");
        }
        if (amount != null) {
            amount.validate();
        }

        if (fee == null) {
            throw new IllegalArgumentException("BalanceSales.fee is required");
        }
        if (fee != null) {
            fee.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Money amount;
        private Money fee;

        public Builder amount(Money value) {
            this.amount = value;
            return this;
        }

        public Builder fee(Money value) {
            this.fee = value;
            return this;
        }

        public BalanceSales build() {
            return new BalanceSales(amount, fee);
        }
    }
}
