package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class MarketLocationShipmentLimits {

    @JsonProperty("accepts_standard")
    private final Boolean acceptsStandard;
    @JsonProperty("accepts_kgt")
    private final Boolean acceptsKgt;
    @JsonProperty("accepts_mgt")
    private final Boolean acceptsMgt;
    @JsonProperty("max_weight_kg")
    private final BigDecimal maxWeightKg;
    @JsonProperty("max_length_cm")
    private final BigDecimal maxLengthCm;
    @JsonProperty("max_width_cm")
    private final BigDecimal maxWidthCm;
    @JsonProperty("max_height_cm")
    private final BigDecimal maxHeightCm;
    @JsonProperty("max_sum_dimensions_cm")
    private final BigDecimal maxSumDimensionsCm;
    @JsonProperty("comment")
    private final String comment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public MarketLocationShipmentLimits(@JsonProperty("accepts_standard") Boolean acceptsStandard,
            @JsonProperty("accepts_kgt") Boolean acceptsKgt,
            @JsonProperty("accepts_mgt") Boolean acceptsMgt,
            @JsonProperty("max_weight_kg") BigDecimal maxWeightKg,
            @JsonProperty("max_length_cm") BigDecimal maxLengthCm,
            @JsonProperty("max_width_cm") BigDecimal maxWidthCm,
            @JsonProperty("max_height_cm") BigDecimal maxHeightCm,
            @JsonProperty("max_sum_dimensions_cm") BigDecimal maxSumDimensionsCm,
            @JsonProperty("comment") String comment) {
        this.acceptsStandard = acceptsStandard;
        this.acceptsKgt = acceptsKgt;
        this.acceptsMgt = acceptsMgt;
        this.maxWeightKg = maxWeightKg;
        this.maxLengthCm = maxLengthCm;
        this.maxWidthCm = maxWidthCm;
        this.maxHeightCm = maxHeightCm;
        this.maxSumDimensionsCm = maxSumDimensionsCm;
        this.comment = comment;
    }

    public Boolean acceptsStandard() {
        return this.acceptsStandard;
    }

    public Boolean acceptsKgt() {
        return this.acceptsKgt;
    }

    public Boolean acceptsMgt() {
        return this.acceptsMgt;
    }

    public BigDecimal maxWeightKg() {
        return this.maxWeightKg;
    }

    public BigDecimal maxLengthCm() {
        return this.maxLengthCm;
    }

    public BigDecimal maxWidthCm() {
        return this.maxWidthCm;
    }

    public BigDecimal maxHeightCm() {
        return this.maxHeightCm;
    }

    public BigDecimal maxSumDimensionsCm() {
        return this.maxSumDimensionsCm;
    }

    public String comment() {
        return this.comment;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarketLocationShipmentLimits)) {
            return false;
        }
        MarketLocationShipmentLimits other = (MarketLocationShipmentLimits) obj;
        return java.util.Objects.equals(this.acceptsStandard, other.acceptsStandard)
                && java.util.Objects.equals(this.acceptsKgt, other.acceptsKgt)
                && java.util.Objects.equals(this.acceptsMgt, other.acceptsMgt)
                && java.util.Objects.equals(this.maxWeightKg, other.maxWeightKg)
                && java.util.Objects.equals(this.maxLengthCm, other.maxLengthCm)
                && java.util.Objects.equals(this.maxWidthCm, other.maxWidthCm)
                && java.util.Objects.equals(this.maxHeightCm, other.maxHeightCm)
                && java.util.Objects.equals(this.maxSumDimensionsCm, other.maxSumDimensionsCm)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.acceptsStandard, this.acceptsKgt, this.acceptsMgt,
                this.maxWeightKg, this.maxLengthCm, this.maxWidthCm, this.maxHeightCm,
                this.maxSumDimensionsCm, this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("MarketLocationShipmentLimits[")
                .append("acceptsStandard=").append(this.acceptsStandard)
                .append(", acceptsKgt=").append(this.acceptsKgt)
                .append(", acceptsMgt=").append(this.acceptsMgt)
                .append(", maxWeightKg=").append(this.maxWeightKg)
                .append(", maxLengthCm=").append(this.maxLengthCm)
                .append(", maxWidthCm=").append(this.maxWidthCm)
                .append(", maxHeightCm=").append(this.maxHeightCm)
                .append(", maxSumDimensionsCm=").append(this.maxSumDimensionsCm)
                .append(", comment=").append(this.comment)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean acceptsStandard;
        private Boolean acceptsKgt;
        private Boolean acceptsMgt;
        private BigDecimal maxWeightKg;
        private BigDecimal maxLengthCm;
        private BigDecimal maxWidthCm;
        private BigDecimal maxHeightCm;
        private BigDecimal maxSumDimensionsCm;
        private String comment;

        public Builder acceptsStandard(Boolean value) {
            this.acceptsStandard = value;
            return this;
        }

        public Builder acceptsKgt(Boolean value) {
            this.acceptsKgt = value;
            return this;
        }

        public Builder acceptsMgt(Boolean value) {
            this.acceptsMgt = value;
            return this;
        }

        public Builder maxWeightKg(BigDecimal value) {
            this.maxWeightKg = value;
            return this;
        }

        public Builder maxLengthCm(BigDecimal value) {
            this.maxLengthCm = value;
            return this;
        }

        public Builder maxWidthCm(BigDecimal value) {
            this.maxWidthCm = value;
            return this;
        }

        public Builder maxHeightCm(BigDecimal value) {
            this.maxHeightCm = value;
            return this;
        }

        public Builder maxSumDimensionsCm(BigDecimal value) {
            this.maxSumDimensionsCm = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public MarketLocationShipmentLimits build() {
            return new MarketLocationShipmentLimits(acceptsStandard, acceptsKgt, acceptsMgt, maxWeightKg,
                    maxLengthCm, maxWidthCm, maxHeightCm, maxSumDimensionsCm, comment);
        }
    }
}
