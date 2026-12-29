package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AccrualEntry {

    @JsonProperty("accrual_type")
    private final Long accrualType;
    @JsonProperty("amount")
    private final Money amount;
    @JsonProperty("calculation")
    private final AccrualEntryCalculation calculation;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AccrualEntry(@JsonProperty("accrual_type") Long accrualType,
            @JsonProperty("amount") Money amount,
            @JsonProperty("calculation") AccrualEntryCalculation calculation) {
        this.accrualType = accrualType;
        this.amount = amount;
        this.calculation = calculation;
    }

    public Long accrualType() {
        return this.accrualType;
    }

    public Money amount() {
        return this.amount;
    }

    public AccrualEntryCalculation calculation() {
        return this.calculation;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccrualEntry)) {
            return false;
        }
        AccrualEntry other = (AccrualEntry) obj;
        return java.util.Objects.equals(this.accrualType, other.accrualType)
                && java.util.Objects.equals(this.amount, other.amount)
                && java.util.Objects.equals(this.calculation, other.calculation);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.accrualType, this.amount, this.calculation);
    }

    @Override
    public String toString() {
        return new StringBuilder("AccrualEntry[")
                .append("accrualType=").append(this.accrualType)
                .append(", amount=").append(this.amount)
                .append(", calculation=").append(this.calculation)
                .append(']').toString();
    }

    public void validate() {
        if (accrualType == null) {
            throw new IllegalArgumentException("AccrualEntry.accrualType is required");
        }

        if (amount == null) {
            throw new IllegalArgumentException("AccrualEntry.amount is required");
        }
        if (amount != null) {
            amount.validate();
        }

        if (calculation != null) {
            calculation.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long accrualType;
        private Money amount;
        private AccrualEntryCalculation calculation;

        public Builder accrualType(Long value) {
            this.accrualType = value;
            return this;
        }

        public Builder amount(Money value) {
            this.amount = value;
            return this;
        }

        public Builder calculation(AccrualEntryCalculation value) {
            this.calculation = value;
            return this;
        }

        public AccrualEntry build() {
            return new AccrualEntry(accrualType, amount, calculation);
        }
    }
}
