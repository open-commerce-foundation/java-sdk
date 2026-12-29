package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class MarketLocationListFilter {

    @JsonProperty("market_location_id")
    private final List<String> marketLocationId;
    @JsonProperty("city")
    private final List<String> city;
    @JsonProperty("is_active")
    private final Boolean isActive;
    @JsonProperty("accepts_kgt")
    private final Boolean acceptsKgt;
    @JsonProperty("accepts_mgt")
    private final Boolean acceptsMgt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public MarketLocationListFilter(@JsonProperty("market_location_id") List<String> marketLocationId,
            @JsonProperty("city") List<String> city,
            @JsonProperty("is_active") Boolean isActive,
            @JsonProperty("accepts_kgt") Boolean acceptsKgt,
            @JsonProperty("accepts_mgt") Boolean acceptsMgt) {
        this.marketLocationId = marketLocationId;
        this.city = city;
        this.isActive = isActive;
        this.acceptsKgt = acceptsKgt;
        this.acceptsMgt = acceptsMgt;
    }

    public List<String> marketLocationId() {
        return this.marketLocationId;
    }

    public List<String> city() {
        return this.city;
    }

    public Boolean isActive() {
        return this.isActive;
    }

    public Boolean acceptsKgt() {
        return this.acceptsKgt;
    }

    public Boolean acceptsMgt() {
        return this.acceptsMgt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarketLocationListFilter)) {
            return false;
        }
        MarketLocationListFilter other = (MarketLocationListFilter) obj;
        return java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.city, other.city)
                && java.util.Objects.equals(this.isActive, other.isActive)
                && java.util.Objects.equals(this.acceptsKgt, other.acceptsKgt)
                && java.util.Objects.equals(this.acceptsMgt, other.acceptsMgt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.marketLocationId, this.city, this.isActive, this.acceptsKgt,
                this.acceptsMgt);
    }

    @Override
    public String toString() {
        return new StringBuilder("MarketLocationListFilter[")
                .append("marketLocationId=").append(this.marketLocationId)
                .append(", city=").append(this.city)
                .append(", isActive=").append(this.isActive)
                .append(", acceptsKgt=").append(this.acceptsKgt)
                .append(", acceptsMgt=").append(this.acceptsMgt)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> marketLocationId;
        private List<String> city;
        private Boolean isActive;
        private Boolean acceptsKgt;
        private Boolean acceptsMgt;

        public Builder marketLocationId(List<String> value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder city(List<String> value) {
            this.city = value;
            return this;
        }

        public Builder isActive(Boolean value) {
            this.isActive = value;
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

        public MarketLocationListFilter build() {
            return new MarketLocationListFilter(marketLocationId, city, isActive, acceptsKgt, acceptsMgt);
        }
    }
}
