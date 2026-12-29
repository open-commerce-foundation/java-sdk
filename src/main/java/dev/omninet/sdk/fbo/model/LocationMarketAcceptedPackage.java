package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketAcceptedPackage {

    @JsonProperty("type")
    private final ShipmentFboPackageType type;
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

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMarketAcceptedPackage(@JsonProperty("type") ShipmentFboPackageType type,
            @JsonProperty("max_weight_kg") BigDecimal maxWeightKg,
            @JsonProperty("max_length_cm") BigDecimal maxLengthCm,
            @JsonProperty("max_width_cm") BigDecimal maxWidthCm,
            @JsonProperty("max_height_cm") BigDecimal maxHeightCm,
            @JsonProperty("max_sum_dimensions_cm") BigDecimal maxSumDimensionsCm) {
        this.type = type;
        this.maxWeightKg = maxWeightKg;
        this.maxLengthCm = maxLengthCm;
        this.maxWidthCm = maxWidthCm;
        this.maxHeightCm = maxHeightCm;
        this.maxSumDimensionsCm = maxSumDimensionsCm;
    }

    public ShipmentFboPackageType type() {
        return this.type;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationMarketAcceptedPackage)) {
            return false;
        }
        LocationMarketAcceptedPackage other = (LocationMarketAcceptedPackage) obj;
        return java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.maxWeightKg, other.maxWeightKg)
                && java.util.Objects.equals(this.maxLengthCm, other.maxLengthCm)
                && java.util.Objects.equals(this.maxWidthCm, other.maxWidthCm)
                && java.util.Objects.equals(this.maxHeightCm, other.maxHeightCm)
                && java.util.Objects.equals(this.maxSumDimensionsCm, other.maxSumDimensionsCm);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.type, this.maxWeightKg, this.maxLengthCm, this.maxWidthCm,
                this.maxHeightCm, this.maxSumDimensionsCm);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMarketAcceptedPackage[")
                .append("type=").append(this.type)
                .append(", maxWeightKg=").append(this.maxWeightKg)
                .append(", maxLengthCm=").append(this.maxLengthCm)
                .append(", maxWidthCm=").append(this.maxWidthCm)
                .append(", maxHeightCm=").append(this.maxHeightCm)
                .append(", maxSumDimensionsCm=").append(this.maxSumDimensionsCm)
                .append(']').toString();
    }

    public void validate() {
        if (type == null) {
            throw new IllegalArgumentException("LocationMarketAcceptedPackage.type is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ShipmentFboPackageType type;
        private BigDecimal maxWeightKg;
        private BigDecimal maxLengthCm;
        private BigDecimal maxWidthCm;
        private BigDecimal maxHeightCm;
        private BigDecimal maxSumDimensionsCm;

        public Builder type(ShipmentFboPackageType value) {
            this.type = value;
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

        public LocationMarketAcceptedPackage build() {
            return new LocationMarketAcceptedPackage(type, maxWeightKg, maxLengthCm, maxWidthCm, maxHeightCm,
                    maxSumDimensionsCm);
        }
    }
}
