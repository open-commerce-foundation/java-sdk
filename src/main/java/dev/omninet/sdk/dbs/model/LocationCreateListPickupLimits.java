package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationCreateListPickupLimits {

    @JsonProperty("length")
    private final BigDecimal length;
    @JsonProperty("width")
    private final BigDecimal width;
    @JsonProperty("height")
    private final BigDecimal height;
    @JsonProperty("weight")
    private final BigDecimal weight;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationCreateListPickupLimits(@JsonProperty("length") BigDecimal length,
            @JsonProperty("width") BigDecimal width,
            @JsonProperty("height") BigDecimal height,
            @JsonProperty("weight") BigDecimal weight) {
        this.length = length;
        this.width = width;
        this.height = height;
        this.weight = weight;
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

    public BigDecimal weight() {
        return this.weight;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationCreateListPickupLimits)) {
            return false;
        }
        LocationCreateListPickupLimits other = (LocationCreateListPickupLimits) obj;
        return java.util.Objects.equals(this.length, other.length)
                && java.util.Objects.equals(this.width, other.width)
                && java.util.Objects.equals(this.height, other.height)
                && java.util.Objects.equals(this.weight, other.weight);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.length, this.width, this.height, this.weight);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationCreateListPickupLimits[")
                .append("length=").append(this.length)
                .append(", width=").append(this.width)
                .append(", height=").append(this.height)
                .append(", weight=").append(this.weight)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private BigDecimal length;
        private BigDecimal width;
        private BigDecimal height;
        private BigDecimal weight;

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

        public Builder weight(BigDecimal value) {
            this.weight = value;
            return this;
        }

        public LocationCreateListPickupLimits build() {
            return new LocationCreateListPickupLimits(length, width, height, weight);
        }
    }
}
