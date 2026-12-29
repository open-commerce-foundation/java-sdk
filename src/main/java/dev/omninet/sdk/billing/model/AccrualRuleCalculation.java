package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AccrualRuleCalculation {

    @JsonProperty("method")
    private final AccrualCalculationMethod method;
    @JsonProperty("base")
    private final AccrualCalculationBase base;
    @JsonProperty("unit")
    private final AccrualCalculationUnit unit;
    @JsonProperty("rate")
    private final Long rate;
    @JsonProperty("min_amount")
    private final Money minAmount;
    @JsonProperty("max_amount")
    private final Money maxAmount;
    @JsonProperty("unit_amount")
    private final Money unitAmount;
    @JsonProperty("components")
    private final List<AccrualSimpleCalculation> components;
    @JsonProperty("metric")
    private final AccrualTierMetric metric;
    @JsonProperty("tiers")
    private final List<AccrualTier> tiers;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AccrualRuleCalculation(@JsonProperty("method") AccrualCalculationMethod method,
            @JsonProperty("base") AccrualCalculationBase base,
            @JsonProperty("unit") AccrualCalculationUnit unit,
            @JsonProperty("rate") Long rate,
            @JsonProperty("min_amount") Money minAmount,
            @JsonProperty("max_amount") Money maxAmount,
            @JsonProperty("unit_amount") Money unitAmount,
            @JsonProperty("components") List<AccrualSimpleCalculation> components,
            @JsonProperty("metric") AccrualTierMetric metric,
            @JsonProperty("tiers") List<AccrualTier> tiers) {
        this.method = method;
        this.base = base;
        this.unit = unit;
        this.rate = rate;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.unitAmount = unitAmount;
        this.components = components;
        this.metric = metric;
        this.tiers = tiers;
    }

    public AccrualCalculationMethod method() {
        return this.method;
    }

    public AccrualCalculationBase base() {
        return this.base;
    }

    public AccrualCalculationUnit unit() {
        return this.unit;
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

    public List<AccrualSimpleCalculation> components() {
        return this.components;
    }

    public AccrualTierMetric metric() {
        return this.metric;
    }

    public List<AccrualTier> tiers() {
        return this.tiers;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccrualRuleCalculation)) {
            return false;
        }
        AccrualRuleCalculation other = (AccrualRuleCalculation) obj;
        return java.util.Objects.equals(this.method, other.method)
                && java.util.Objects.equals(this.base, other.base)
                && java.util.Objects.equals(this.unit, other.unit)
                && java.util.Objects.equals(this.rate, other.rate)
                && java.util.Objects.equals(this.minAmount, other.minAmount)
                && java.util.Objects.equals(this.maxAmount, other.maxAmount)
                && java.util.Objects.equals(this.unitAmount, other.unitAmount)
                && java.util.Objects.equals(this.components, other.components)
                && java.util.Objects.equals(this.metric, other.metric)
                && java.util.Objects.equals(this.tiers, other.tiers);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.method, this.base, this.unit, this.rate, this.minAmount,
                this.maxAmount, this.unitAmount, this.components, this.metric, this.tiers);
    }

    @Override
    public String toString() {
        return new StringBuilder("AccrualRuleCalculation[")
                .append("method=").append(this.method)
                .append(", base=").append(this.base)
                .append(", unit=").append(this.unit)
                .append(", rate=").append(this.rate)
                .append(", minAmount=").append(this.minAmount)
                .append(", maxAmount=").append(this.maxAmount)
                .append(", unitAmount=").append(this.unitAmount)
                .append(", components=").append(this.components)
                .append(", metric=").append(this.metric)
                .append(", tiers=").append(this.tiers)
                .append(']').toString();
    }

    public void validate() {
        if (method == null) {
            throw new IllegalArgumentException("AccrualRuleCalculation.method is required");
        }

        if (base == null) {
            throw new IllegalArgumentException("AccrualRuleCalculation.base is required");
        }

        if (unit == null) {
            throw new IllegalArgumentException("AccrualRuleCalculation.unit is required");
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

        if (components != null && components.size() < 1) {
            throw new IllegalArgumentException("components minItems 1");
        }
        if (components != null) {
            for (var item2 : components) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (tiers != null && tiers.size() < 1) {
            throw new IllegalArgumentException("tiers minItems 1");
        }
        if (tiers != null) {
            for (var item2 : tiers) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private AccrualCalculationMethod method;
        private AccrualCalculationBase base;
        private AccrualCalculationUnit unit;
        private Long rate;
        private Money minAmount;
        private Money maxAmount;
        private Money unitAmount;
        private List<AccrualSimpleCalculation> components;
        private AccrualTierMetric metric;
        private List<AccrualTier> tiers;

        public Builder method(AccrualCalculationMethod value) {
            this.method = value;
            return this;
        }

        public Builder base(AccrualCalculationBase value) {
            this.base = value;
            return this;
        }

        public Builder unit(AccrualCalculationUnit value) {
            this.unit = value;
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

        public Builder components(List<AccrualSimpleCalculation> value) {
            this.components = value;
            return this;
        }

        public Builder metric(AccrualTierMetric value) {
            this.metric = value;
            return this;
        }

        public Builder tiers(List<AccrualTier> value) {
            this.tiers = value;
            return this;
        }

        public AccrualRuleCalculation build() {
            return new AccrualRuleCalculation(method, base, unit, rate, minAmount, maxAmount, unitAmount,
                    components, metric, tiers);
        }
    }
}
