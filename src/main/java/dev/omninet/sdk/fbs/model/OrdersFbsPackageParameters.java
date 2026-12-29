package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsPackageParameters {

    @JsonProperty("weight_kg")
    private final BigDecimal weightKg;
    @JsonProperty("length_cm")
    private final BigDecimal lengthCm;
    @JsonProperty("width_cm")
    private final BigDecimal widthCm;
    @JsonProperty("height_cm")
    private final BigDecimal heightCm;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsPackageParameters(@JsonProperty("weight_kg") BigDecimal weightKg,
            @JsonProperty("length_cm") BigDecimal lengthCm,
            @JsonProperty("width_cm") BigDecimal widthCm,
            @JsonProperty("height_cm") BigDecimal heightCm) {
        this.weightKg = weightKg;
        this.lengthCm = lengthCm;
        this.widthCm = widthCm;
        this.heightCm = heightCm;
    }

    public BigDecimal weightKg() {
        return this.weightKg;
    }

    public BigDecimal lengthCm() {
        return this.lengthCm;
    }

    public BigDecimal widthCm() {
        return this.widthCm;
    }

    public BigDecimal heightCm() {
        return this.heightCm;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsPackageParameters)) {
            return false;
        }
        OrdersFbsPackageParameters other = (OrdersFbsPackageParameters) obj;
        return java.util.Objects.equals(this.weightKg, other.weightKg)
                && java.util.Objects.equals(this.lengthCm, other.lengthCm)
                && java.util.Objects.equals(this.widthCm, other.widthCm)
                && java.util.Objects.equals(this.heightCm, other.heightCm);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.weightKg, this.lengthCm, this.widthCm, this.heightCm);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsPackageParameters[")
                .append("weightKg=").append(this.weightKg)
                .append(", lengthCm=").append(this.lengthCm)
                .append(", widthCm=").append(this.widthCm)
                .append(", heightCm=").append(this.heightCm)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private BigDecimal weightKg;
        private BigDecimal lengthCm;
        private BigDecimal widthCm;
        private BigDecimal heightCm;

        public Builder weightKg(BigDecimal value) {
            this.weightKg = value;
            return this;
        }

        public Builder lengthCm(BigDecimal value) {
            this.lengthCm = value;
            return this;
        }

        public Builder widthCm(BigDecimal value) {
            this.widthCm = value;
            return this;
        }

        public Builder heightCm(BigDecimal value) {
            this.heightCm = value;
            return this;
        }

        public OrdersFbsPackageParameters build() {
            return new OrdersFbsPackageParameters(weightKg, lengthCm, widthCm, heightCm);
        }
    }
}
