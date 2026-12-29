package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AccrualEntryCalculationComponent {

    @JsonProperty("method")
    private final AccrualSimpleCalculationMethod method;
    @JsonProperty("base_amount")
    private final Money baseAmount;
    @JsonProperty("rate")
    private final Long rate;
    @JsonProperty("unit_amount")
    private final Money unitAmount;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AccrualEntryCalculationComponent(@JsonProperty("method") AccrualSimpleCalculationMethod method,
            @JsonProperty("base_amount") Money baseAmount,
            @JsonProperty("rate") Long rate,
            @JsonProperty("unit_amount") Money unitAmount) {
        this.method = method;
        this.baseAmount = baseAmount;
        this.rate = rate;
        this.unitAmount = unitAmount;
    }

    public AccrualSimpleCalculationMethod method() {
        return this.method;
    }

    public Money baseAmount() {
        return this.baseAmount;
    }

    public Long rate() {
        return this.rate;
    }

    public Money unitAmount() {
        return this.unitAmount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccrualEntryCalculationComponent)) {
            return false;
        }
        AccrualEntryCalculationComponent other = (AccrualEntryCalculationComponent) obj;
        return java.util.Objects.equals(this.method, other.method)
                && java.util.Objects.equals(this.baseAmount, other.baseAmount)
                && java.util.Objects.equals(this.rate, other.rate)
                && java.util.Objects.equals(this.unitAmount, other.unitAmount);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.method, this.baseAmount, this.rate, this.unitAmount);
    }

    @Override
    public String toString() {
        return new StringBuilder("AccrualEntryCalculationComponent[")
                .append("method=").append(this.method)
                .append(", baseAmount=").append(this.baseAmount)
                .append(", rate=").append(this.rate)
                .append(", unitAmount=").append(this.unitAmount)
                .append(']').toString();
    }

    public void validate() {
        if (method == null) {
            throw new IllegalArgumentException("AccrualEntryCalculationComponent.method is required");
        }

        if (baseAmount != null) {
            baseAmount.validate();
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
        private Money baseAmount;
        private Long rate;
        private Money unitAmount;

        public Builder method(AccrualSimpleCalculationMethod value) {
            this.method = value;
            return this;
        }

        public Builder baseAmount(Money value) {
            this.baseAmount = value;
            return this;
        }

        public Builder rate(Long value) {
            this.rate = value;
            return this;
        }

        public Builder unitAmount(Money value) {
            this.unitAmount = value;
            return this;
        }

        public AccrualEntryCalculationComponent build() {
            return new AccrualEntryCalculationComponent(method, baseAmount, rate, unitAmount);
        }
    }
}
