package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListDimensionsSection {

    @JsonProperty("weight")
    private final BigDecimal weight;
    @JsonProperty("weight_unit")
    private final String weightUnit;
    @JsonProperty("length")
    private final BigDecimal length;
    @JsonProperty("width")
    private final BigDecimal width;
    @JsonProperty("height")
    private final BigDecimal height;
    @JsonProperty("dimensions_unit")
    private final String dimensionsUnit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListDimensionsSection(@JsonProperty("weight") BigDecimal weight,
            @JsonProperty("weight_unit") String weightUnit,
            @JsonProperty("length") BigDecimal length,
            @JsonProperty("width") BigDecimal width,
            @JsonProperty("height") BigDecimal height,
            @JsonProperty("dimensions_unit") String dimensionsUnit) {
        this.weight = weight;
        this.weightUnit = weightUnit;
        this.length = length;
        this.width = width;
        this.height = height;
        this.dimensionsUnit = dimensionsUnit;
    }

    public BigDecimal weight() {
        return this.weight;
    }

    public String weightUnit() {
        return this.weightUnit;
    }

    public BigDecimal length() {
        return this.length;
    }

    public BigDecimal width() {
        return this.width;
    }

    public BigDecimal height() {
        return this.height;
    }

    public String dimensionsUnit() {
        return this.dimensionsUnit;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalListDimensionsSection)) {
            return false;
        }
        ProductCardPhysicalListDimensionsSection other = (ProductCardPhysicalListDimensionsSection) obj;
        return java.util.Objects.equals(this.weight, other.weight)
                && java.util.Objects.equals(this.weightUnit, other.weightUnit)
                && java.util.Objects.equals(this.length, other.length)
                && java.util.Objects.equals(this.width, other.width)
                && java.util.Objects.equals(this.height, other.height)
                && java.util.Objects.equals(this.dimensionsUnit, other.dimensionsUnit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.weight, this.weightUnit, this.length, this.width, this.height,
                this.dimensionsUnit);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalListDimensionsSection[")
                .append("weight=").append(this.weight)
                .append(", weightUnit=").append(this.weightUnit)
                .append(", length=").append(this.length)
                .append(", width=").append(this.width)
                .append(", height=").append(this.height)
                .append(", dimensionsUnit=").append(this.dimensionsUnit)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private BigDecimal weight;
        private String weightUnit;
        private BigDecimal length;
        private BigDecimal width;
        private BigDecimal height;
        private String dimensionsUnit;

        public Builder weight(BigDecimal value) {
            this.weight = value;
            return this;
        }

        public Builder weightUnit(String value) {
            this.weightUnit = value;
            return this;
        }

        public Builder length(BigDecimal value) {
            this.length = value;
            return this;
        }

        public Builder width(BigDecimal value) {
            this.width = value;
            return this;
        }

        public Builder height(BigDecimal value) {
            this.height = value;
            return this;
        }

        public Builder dimensionsUnit(String value) {
            this.dimensionsUnit = value;
            return this;
        }

        public ProductCardPhysicalListDimensionsSection build() {
            return new ProductCardPhysicalListDimensionsSection(weight, weightUnit, length, width, height,
                    dimensionsUnit);
        }
    }
}
