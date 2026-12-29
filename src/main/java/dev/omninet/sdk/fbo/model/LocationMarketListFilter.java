package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketListFilter {

    @JsonProperty("market_location_ids")
    private final List<String> marketLocationIds;
    @JsonProperty("cities")
    private final List<String> cities;
    @JsonProperty("location_types")
    private final List<LocationMarketLocationType> locationTypes;
    @JsonProperty("models")
    private final List<LocationMarketModel> models;
    @JsonProperty("fbo")
    private final LocationMarketFboFilter fbo;
    @JsonProperty("fbs")
    private final LocationMarketFbsFilter fbs;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMarketListFilter(@JsonProperty("market_location_ids") List<String> marketLocationIds,
            @JsonProperty("cities") List<String> cities,
            @JsonProperty("location_types") List<LocationMarketLocationType> locationTypes,
            @JsonProperty("models") List<LocationMarketModel> models,
            @JsonProperty("fbo") LocationMarketFboFilter fbo,
            @JsonProperty("fbs") LocationMarketFbsFilter fbs) {
        this.marketLocationIds = marketLocationIds;
        this.cities = cities;
        this.locationTypes = locationTypes;
        this.models = models;
        this.fbo = fbo;
        this.fbs = fbs;
    }

    public List<String> marketLocationIds() {
        return this.marketLocationIds;
    }

    public List<String> cities() {
        return this.cities;
    }

    public List<LocationMarketLocationType> locationTypes() {
        return this.locationTypes;
    }

    public List<LocationMarketModel> models() {
        return this.models;
    }

    public LocationMarketFboFilter fbo() {
        return this.fbo;
    }

    public LocationMarketFbsFilter fbs() {
        return this.fbs;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationMarketListFilter)) {
            return false;
        }
        LocationMarketListFilter other = (LocationMarketListFilter) obj;
        return java.util.Objects.equals(this.marketLocationIds, other.marketLocationIds)
                && java.util.Objects.equals(this.cities, other.cities)
                && java.util.Objects.equals(this.locationTypes, other.locationTypes)
                && java.util.Objects.equals(this.models, other.models)
                && java.util.Objects.equals(this.fbo, other.fbo)
                && java.util.Objects.equals(this.fbs, other.fbs);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.marketLocationIds, this.cities, this.locationTypes, this.models,
                this.fbo, this.fbs);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMarketListFilter[")
                .append("marketLocationIds=").append(this.marketLocationIds)
                .append(", cities=").append(this.cities)
                .append(", locationTypes=").append(this.locationTypes)
                .append(", models=").append(this.models)
                .append(", fbo=").append(this.fbo)
                .append(", fbs=").append(this.fbs)
                .append(']').toString();
    }

    public void validate() {
        if (marketLocationIds != null
                && new java.util.HashSet<>(marketLocationIds).size() != marketLocationIds.size()) {
            throw new IllegalArgumentException("marketLocationIds must contain unique items");
        }

        if (cities != null && new java.util.HashSet<>(cities).size() != cities.size()) {
            throw new IllegalArgumentException("cities must contain unique items");
        }

        if (locationTypes != null && new java.util.HashSet<>(locationTypes).size() != locationTypes.size()) {
            throw new IllegalArgumentException("locationTypes must contain unique items");
        }

        if (models != null && models.size() < 1) {
            throw new IllegalArgumentException("models minItems 1");
        }
        if (models != null && new java.util.HashSet<>(models).size() != models.size()) {
            throw new IllegalArgumentException("models must contain unique items");
        }

        if (fbo != null) {
            fbo.validate();
        }

        if (fbs != null) {
            fbs.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> marketLocationIds;
        private List<String> cities;
        private List<LocationMarketLocationType> locationTypes;
        private List<LocationMarketModel> models;
        private LocationMarketFboFilter fbo;
        private LocationMarketFbsFilter fbs;

        public Builder marketLocationIds(List<String> value) {
            this.marketLocationIds = value;
            return this;
        }

        public Builder cities(List<String> value) {
            this.cities = value;
            return this;
        }

        public Builder locationTypes(List<LocationMarketLocationType> value) {
            this.locationTypes = value;
            return this;
        }

        public Builder models(List<LocationMarketModel> value) {
            this.models = value;
            return this;
        }

        public Builder fbo(LocationMarketFboFilter value) {
            this.fbo = value;
            return this;
        }

        public Builder fbs(LocationMarketFbsFilter value) {
            this.fbs = value;
            return this;
        }

        public LocationMarketListFilter build() {
            return new LocationMarketListFilter(marketLocationIds, cities, locationTypes, models, fbo, fbs);
        }
    }
}
