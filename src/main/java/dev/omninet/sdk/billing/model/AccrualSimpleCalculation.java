package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AccrualSimpleCalculation {

    @JsonProperty("method")
    private final AccrualSimpleCalculationMethod method;
    @JsonProperty("base")
    private final AccrualCalculationBase base;
    @JsonProperty("rate")
    private final Long rate;
    @JsonProperty("min_amount")
    private final Money minAmount;
    @JsonProperty("max_amount")
    private final Money maxAmount;
    @JsonProperty("unit_amount")
    private final Money unitAmount;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AccrualSimpleCalculation(@JsonProperty("method") AccrualSimpleCalculationMethod method,
            @JsonProperty("base") AccrualCalculationBase base,
            @JsonProperty("rate") Long rate,
            @JsonProperty("min_amount") Money minAmount,
            @JsonProperty("max_amount") Money maxAmount,
            @JsonProperty("unit_amount") Money unitAmount) {
        this.method = method;
        this.base = base;
        this.rate = rate;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.unitAmount = unitAmount;
    }

    public AccrualSimpleCalculationMethod method() {
        return this.method;
    }

    public AccrualCalculationBase base() {
        return this.base;
    }

    public Long rate() {
        return this.rate;
    }

    public Money minAmount() {
        return this.minAmount;
    }

    public Money maxAmount() {
        return this.maxAmount;
    }

    public Money unitAmount() {
        return this.unitAmount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccrualSimpleCalculation)) {
            return false;
        }
        AccrualSimpleCalculation other = (AccrualSimpleCalculation) obj;
        return java.util.Objects.equals(this.method, other.method)
                && java.util.Objects.equals(this.base, other.base)
                && java.util.Objects.equals(this.rate, other.rate)
                && java.util.Objects.equals(this.minAmount, other.minAmount)
                && java.util.Objects.equals(this.maxAmount, other.maxAmount)
                && java.util.Objects.equals(this.unitAmount, other.unitAmount);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.method, this.base, this.rate, this.minAmount, this.maxAmount,
                this.unitAmount);
    }

    @Override
    public String toString() {
        return new StringBuilder("AccrualSimpleCalculation[")
                .append("method=").append(this.method)
                .append(", base=").append(this.base)
                .append(", rate=").append(this.rate)
                .append(", minAmount=").append(this.minAmount)
                .append(", maxAmount=").append(this.maxAmount)
                .append(", unitAmount=").append(this.unitAmount)
                .append(']').toString();
    }

    public void validate() {
        if (method == null) {
            throw new IllegalArgumentException("AccrualSimpleCalculation.method is required");
        }

        if (base == null) {
            throw new IllegalArgumentException("AccrualSimpleCalculation.base is required");
        }

        if (minAmount != null) {
            minAmount.validate();
        }

        if (maxAmount != null) {
            maxAmount.validate();
        }

        if (unitAmount != null) {
            unitAmount.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private AccrualSimpleCalculationMethod method;
        private AccrualCalculationBase base;
        private Long rate;
        private Money minAmount;
        private Money maxAmount;
        private Money unitAmount;

        public Builder method(AccrualSimpleCalculationMethod value) {
            this.method = value;
            return this;
        }

        public Builder base(AccrualCalculationBase value) {
            this.base = value;
            return this;
        }

        public Builder rate(Long value) {
            this.rate = value;
            return this;
        }

        public Builder minAmount(Money value) {
            this.minAmount = value;
            return this;
        }

        public Builder maxAmount(Money value) {
            this.maxAmount = value;
            return this;
        }

        public Builder unitAmount(Money value) {
            this.unitAmount = value;
            return this;
        }

        public AccrualSimpleCalculation build() {
            return new AccrualSimpleCalculation(method, base, rate, minAmount, maxAmount, unitAmount);
        }
    }
}
