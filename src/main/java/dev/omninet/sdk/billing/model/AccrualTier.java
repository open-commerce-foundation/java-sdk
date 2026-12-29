package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AccrualTier {

    @JsonProperty("metric_from")
    private final BigDecimal metricFrom;
    @JsonProperty("metric_to")
    private final BigDecimal metricTo;
    @JsonProperty("tier_calculation")
    private final AccrualSimpleCalculation tierCalculation;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AccrualTier(@JsonProperty("metric_from") BigDecimal metricFrom,
            @JsonProperty("metric_to") BigDecimal metricTo,
            @JsonProperty("tier_calculation") AccrualSimpleCalculation tierCalculation) {
        this.metricFrom = metricFrom;
        this.metricTo = metricTo;
        this.tierCalculation = tierCalculation;
    }

    public BigDecimal metricFrom() {
        return this.metricFrom;
    }

    public BigDecimal metricTo() {
        return this.metricTo;
    }

    public AccrualSimpleCalculation tierCalculation() {
        return this.tierCalculation;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccrualTier)) {
            return false;
        }
        AccrualTier other = (AccrualTier) obj;
        return java.util.Objects.equals(this.metricFrom, other.metricFrom)
                && java.util.Objects.equals(this.metricTo, other.metricTo)
                && java.util.Objects.equals(this.tierCalculation, other.tierCalculation);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.metricFrom, this.metricTo, this.tierCalculation);
    }

    @Override
    public String toString() {
        return new StringBuilder("AccrualTier[")
                .append("metricFrom=").append(this.metricFrom)
                .append(", metricTo=").append(this.metricTo)
                .append(", tierCalculation=").append(this.tierCalculation)
                .append(']').toString();
    }

    public void validate() {
        if (metricFrom == null) {
            throw new IllegalArgumentException("AccrualTier.metricFrom is required");
        }

        if (tierCalculation == null) {
            throw new IllegalArgumentException("AccrualTier.tierCalculation is required");
        }
        if (tierCalculation != null) {
            tierCalculation.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private BigDecimal metricFrom;
        private BigDecimal metricTo;
        private AccrualSimpleCalculation tierCalculation;

        public Builder metricFrom(BigDecimal value) {
            this.metricFrom = value;
            return this;
        }

        public Builder metricTo(BigDecimal value) {
            this.metricTo = value;
            return this;
        }

        public Builder tierCalculation(AccrualSimpleCalculation value) {
            this.tierCalculation = value;
            return this;
        }

        public AccrualTier build() {
            return new AccrualTier(metricFrom, metricTo, tierCalculation);
        }
    }
}
