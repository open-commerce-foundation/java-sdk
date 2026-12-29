package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AccrualEntryCalculation {

    @JsonProperty("rule_id")
    private final String ruleId;
    @JsonProperty("method")
    private final AccrualCalculationMethod method;
    @JsonProperty("base_amount")
    private final Money baseAmount;
    @JsonProperty("rate")
    private final Long rate;
    @JsonProperty("quantity")
    private final BigDecimal quantity;
    @JsonProperty("quantity_unit")
    private final AccrualTierMetric quantityUnit;
    @JsonProperty("unit_amount")
    private final Money unitAmount;
    @JsonProperty("components")
    private final List<AccrualEntryCalculationComponent> components;
    @JsonProperty("parameters")
    private final Map<String, Object> parameters;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AccrualEntryCalculation(@JsonProperty("rule_id") String ruleId,
            @JsonProperty("method") AccrualCalculationMethod method,
            @JsonProperty("base_amount") Money baseAmount,
            @JsonProperty("rate") Long rate,
            @JsonProperty("quantity") BigDecimal quantity,
            @JsonProperty("quantity_unit") AccrualTierMetric quantityUnit,
            @JsonProperty("unit_amount") Money unitAmount,
            @JsonProperty("components") List<AccrualEntryCalculationComponent> components,
            @JsonProperty("parameters") Map<String, Object> parameters) {
        this.ruleId = ruleId;
        this.method = method;
        this.baseAmount = baseAmount;
        this.rate = rate;
        this.quantity = quantity;
        this.quantityUnit = quantityUnit;
        this.unitAmount = unitAmount;
        this.components = components;
        this.parameters = parameters;
    }

    public String ruleId() {
        return this.ruleId;
    }

    public AccrualCalculationMethod method() {
        return this.method;
    }

    public Money baseAmount() {
        return this.baseAmount;
    }

    public Long rate() {
        return this.rate;
    }

    public BigDecimal quantity() {
        return this.quantity;
    }

    public AccrualTierMetric quantityUnit() {
        return this.quantityUnit;
    }

    public Money unitAmount() {
        return this.unitAmount;
    }

    public List<AccrualEntryCalculationComponent> components() {
        return this.components;
    }

    public Map<String, Object> parameters() {
        return this.parameters;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccrualEntryCalculation)) {
            return false;
        }
        AccrualEntryCalculation other = (AccrualEntryCalculation) obj;
        return java.util.Objects.equals(this.ruleId, other.ruleId)
                && java.util.Objects.equals(this.method, other.method)
                && java.util.Objects.equals(this.baseAmount, other.baseAmount)
                && java.util.Objects.equals(this.rate, other.rate)
                && java.util.Objects.equals(this.quantity, other.quantity)
                && java.util.Objects.equals(this.quantityUnit, other.quantityUnit)
                && java.util.Objects.equals(this.unitAmount, other.unitAmount)
                && java.util.Objects.equals(this.components, other.components)
                && java.util.Objects.equals(this.parameters, other.parameters);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.ruleId, this.method, this.baseAmount, this.rate, this.quantity,
                this.quantityUnit, this.unitAmount, this.components, this.parameters);
    }

    @Override
    public String toString() {
        return new StringBuilder("AccrualEntryCalculation[")
                .append("ruleId=").append(this.ruleId)
                .append(", method=").append(this.method)
                .append(", baseAmount=").append(this.baseAmount)
                .append(", rate=").append(this.rate)
                .append(", quantity=").append(this.quantity)
                .append(", quantityUnit=").append(this.quantityUnit)
                .append(", unitAmount=").append(this.unitAmount)
                .append(", components=").append(this.components)
                .append(", parameters=").append(this.parameters)
                .append(']').toString();
    }

    public void validate() {
        if (method == null) {
            throw new IllegalArgumentException("AccrualEntryCalculation.method is required");
        }

        if (baseAmount != null) {
            baseAmount.validate();
        }

        if (unitAmount != null) {
            unitAmount.validate();
        }

        if (components != null) {
            for (var item2 : components) {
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

        private String ruleId;
        private AccrualCalculationMethod method;
        private Money baseAmount;
        private Long rate;
        private BigDecimal quantity;
        private AccrualTierMetric quantityUnit;
        private Money unitAmount;
        private List<AccrualEntryCalculationComponent> components;
        private Map<String, Object> parameters;

        public Builder ruleId(String value) {
            this.ruleId = value;
            return this;
        }

        public Builder method(AccrualCalculationMethod value) {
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

        public Builder quantity(BigDecimal value) {
            this.quantity = value;
            return this;
        }

        public Builder quantityUnit(AccrualTierMetric value) {
            this.quantityUnit = value;
            return this;
        }

        public Builder unitAmount(Money value) {
            this.unitAmount = value;
            return this;
        }

        public Builder components(List<AccrualEntryCalculationComponent> value) {
            this.components = value;
            return this;
        }

        public Builder parameters(Map<String, Object> value) {
            this.parameters = value;
            return this;
        }

        public AccrualEntryCalculation build() {
            return new AccrualEntryCalculation(ruleId, method, baseAmount, rate, quantity, quantityUnit,
                    unitAmount, components, parameters);
        }
    }
}
