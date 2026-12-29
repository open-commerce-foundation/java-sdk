package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketFbsShipmentLimits {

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
    public LocationMarketFbsShipmentLimits(@JsonProperty("max_weight_kg") BigDecimal maxWeightKg,
            @JsonProperty("max_length_cm") BigDecimal maxLengthCm,
            @JsonProperty("max_width_cm") BigDecimal maxWidthCm,
            @JsonProperty("max_height_cm") BigDecimal maxHeightCm,
            @JsonProperty("max_sum_dimensions_cm") BigDecimal maxSumDimensionsCm,
            @JsonProperty("comment") String comment) {
        this.maxWeightKg = maxWeightKg;
        this.maxLengthCm = maxLengthCm;
        this.maxWidthCm = maxWidthCm;
        this.maxHeightCm = maxHeightCm;
        this.maxSumDimensionsCm = maxSumDimensionsCm;
        this.comment = comment;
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
        if (!(obj instanceof LocationMarketFbsShipmentLimits)) {
            return false;
        }
        LocationMarketFbsShipmentLimits other = (LocationMarketFbsShipmentLimits) obj;
        return java.util.Objects.equals(this.maxWeightKg, other.maxWeightKg)
                && java.util.Objects.equals(this.maxLengthCm, other.maxLengthCm)
                && java.util.Objects.equals(this.maxWidthCm, other.maxWidthCm)
                && java.util.Objects.equals(this.maxHeightCm, other.maxHeightCm)
                && java.util.Objects.equals(this.maxSumDimensionsCm, other.maxSumDimensionsCm)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.maxWeightKg, this.maxLengthCm, this.maxWidthCm, this.maxHeightCm,
                this.maxSumDimensionsCm, this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMarketFbsShipmentLimits[")
                .append("maxWeightKg=").append(this.maxWeightKg)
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

        private BigDecimal maxWeightKg;
        private BigDecimal maxLengthCm;
        private BigDecimal maxWidthCm;
        private BigDecimal maxHeightCm;
        private BigDecimal maxSumDimensionsCm;
        private String comment;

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

        public LocationMarketFbsShipmentLimits build() {
            return new LocationMarketFbsShipmentLimits(maxWeightKg, maxLengthCm, maxWidthCm, maxHeightCm,
                    maxSumDimensionsCm, comment);
        }
    }
}
