package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BalanceOtherAccrual {

    @JsonProperty("accrual_type")
    private final Long accrualType;
    @JsonProperty("amount")
    private final Money amount;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BalanceOtherAccrual(@JsonProperty("accrual_type") Long accrualType,
            @JsonProperty("amount") Money amount) {
        this.accrualType = accrualType;
        this.amount = amount;
    }

    public Long accrualType() {
        return this.accrualType;
    }

    public Money amount() {
        return this.amount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BalanceOtherAccrual)) {
            return false;
        }
        BalanceOtherAccrual other = (BalanceOtherAccrual) obj;
        return java.util.Objects.equals(this.accrualType, other.accrualType)
                && java.util.Objects.equals(this.amount, other.amount);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.accrualType, this.amount);
    }

    @Override
    public String toString() {
        return new StringBuilder("BalanceOtherAccrual[")
                .append("accrualType=").append(this.accrualType)
                .append(", amount=").append(this.amount)
                .append(']').toString();
    }

    public void validate() {
        if (accrualType == null) {
            throw new IllegalArgumentException("BalanceOtherAccrual.accrualType is required");
        }

        if (amount == null) {
            throw new IllegalArgumentException("BalanceOtherAccrual.amount is required");
        }
        if (amount != null) {
            amount.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long accrualType;
        private Money amount;

        public Builder accrualType(Long value) {
            this.accrualType = value;
            return this;
        }

        public Builder amount(Money value) {
            this.amount = value;
            return this;
        }

        public BalanceOtherAccrual build() {
            return new BalanceOtherAccrual(accrualType, amount);
        }
    }
}
