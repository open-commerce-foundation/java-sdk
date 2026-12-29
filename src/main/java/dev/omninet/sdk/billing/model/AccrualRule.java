package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AccrualRule {

    @JsonProperty("rule_id")
    private final String ruleId;
    @JsonProperty("valid_from")
    private final OffsetDateTime validFrom;
    @JsonProperty("valid_to")
    private final OffsetDateTime validTo;
    @JsonProperty("comment")
    private final String comment;
    @JsonProperty("calculation")
    private final AccrualRuleCalculation calculation;
    @JsonProperty("applicability")
    private final AccrualApplicability applicability;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AccrualRule(@JsonProperty("rule_id") String ruleId,
            @JsonProperty("valid_from") OffsetDateTime validFrom,
            @JsonProperty("valid_to") OffsetDateTime validTo,
            @JsonProperty("comment") String comment,
            @JsonProperty("calculation") AccrualRuleCalculation calculation,
            @JsonProperty("applicability") AccrualApplicability applicability) {
        this.ruleId = ruleId;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.comment = comment;
        this.calculation = calculation;
        this.applicability = applicability;
    }

    public String ruleId() {
        return this.ruleId;
    }

    public OffsetDateTime validFrom() {
        return this.validFrom;
    }

    public OffsetDateTime validTo() {
        return this.validTo;
    }

    public String comment() {
        return this.comment;
    }

    public AccrualRuleCalculation calculation() {
        return this.calculation;
    }

    public AccrualApplicability applicability() {
        return this.applicability;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccrualRule)) {
            return false;
        }
        AccrualRule other = (AccrualRule) obj;
        return java.util.Objects.equals(this.ruleId, other.ruleId)
                && java.util.Objects.equals(this.validFrom, other.validFrom)
                && java.util.Objects.equals(this.validTo, other.validTo)
                && java.util.Objects.equals(this.comment, other.comment)
                && java.util.Objects.equals(this.calculation, other.calculation)
                && java.util.Objects.equals(this.applicability, other.applicability);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.ruleId, this.validFrom, this.validTo, this.comment,
                this.calculation, this.applicability);
    }

    @Override
    public String toString() {
        return new StringBuilder("AccrualRule[")
                .append("ruleId=").append(this.ruleId)
                .append(", validFrom=").append(this.validFrom)
                .append(", validTo=").append(this.validTo)
                .append(", comment=").append(this.comment)
                .append(", calculation=").append(this.calculation)
                .append(", applicability=").append(this.applicability)
                .append(']').toString();
    }

    public void validate() {
        if (ruleId == null) {
            throw new IllegalArgumentException("AccrualRule.ruleId is required");
        }

        if (validFrom == null) {
            throw new IllegalArgumentException("AccrualRule.validFrom is required");
        }

        if (calculation == null) {
            throw new IllegalArgumentException("AccrualRule.calculation is required");
        }
        if (calculation != null) {
            calculation.validate();
        }

        if (applicability == null) {
            throw new IllegalArgumentException("AccrualRule.applicability is required");
        }
        if (applicability != null) {
            applicability.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String ruleId;
        private OffsetDateTime validFrom;
        private OffsetDateTime validTo;
        private String comment;
        private AccrualRuleCalculation calculation;
        private AccrualApplicability applicability;

        public Builder ruleId(String value) {
            this.ruleId = value;
            return this;
        }

        public Builder validFrom(OffsetDateTime value) {
            this.validFrom = value;
            return this;
        }

        public Builder validTo(OffsetDateTime value) {
            this.validTo = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public Builder calculation(AccrualRuleCalculation value) {
            this.calculation = value;
            return this;
        }

        public Builder applicability(AccrualApplicability value) {
            this.applicability = value;
            return this;
        }

        public AccrualRule build() {
            return new AccrualRule(ruleId, validFrom, validTo, comment, calculation, applicability);
        }
    }
}
