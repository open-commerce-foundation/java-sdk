package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketListItem {

    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("location_type")
    private final LocationMarketLocationType locationType;
    @JsonProperty("city")
    private final String city;
    @JsonProperty("address_tail")
    private final String addressTail;
    @JsonProperty("timezone")
    private final String timezone;
    @JsonProperty("fbo")
    private final LocationMarketFbo fbo;
    @JsonProperty("fbs")
    private final LocationMarketFbs fbs;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMarketListItem(@JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("name") String name,
            @JsonProperty("location_type") LocationMarketLocationType locationType,
            @JsonProperty("city") String city,
            @JsonProperty("address_tail") String addressTail,
            @JsonProperty("timezone") String timezone,
            @JsonProperty("fbo") LocationMarketFbo fbo,
            @JsonProperty("fbs") LocationMarketFbs fbs) {
        this.marketLocationId = marketLocationId;
        this.name = name;
        this.locationType = locationType;
        this.city = city;
        this.addressTail = addressTail;
        this.timezone = timezone;
        this.fbo = fbo;
        this.fbs = fbs;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public String name() {
        return this.name;
    }

    public LocationMarketLocationType locationType() {
        return this.locationType;
    }

    public String city() {
        return this.city;
    }

    public String addressTail() {
        return this.addressTail;
    }

    public String timezone() {
        return this.timezone;
    }

    public LocationMarketFbo fbo() {
        return this.fbo;
    }

    public LocationMarketFbs fbs() {
        return this.fbs;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationMarketListItem)) {
            return false;
        }
        LocationMarketListItem other = (LocationMarketListItem) obj;
        return java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.locationType, other.locationType)
                && java.util.Objects.equals(this.city, other.city)
                && java.util.Objects.equals(this.addressTail, other.addressTail)
                && java.util.Objects.equals(this.timezone, other.timezone)
                && java.util.Objects.equals(this.fbo, other.fbo)
                && java.util.Objects.equals(this.fbs, other.fbs);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.marketLocationId, this.name, this.locationType, this.city,
                this.addressTail, this.timezone, this.fbo, this.fbs);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMarketListItem[")
                .append("marketLocationId=").append(this.marketLocationId)
                .append(", name=").append(this.name)
                .append(", locationType=").append(this.locationType)
                .append(", city=").append(this.city)
                .append(", addressTail=").append(this.addressTail)
                .append(", timezone=").append(this.timezone)
                .append(", fbo=").append(this.fbo)
                .append(", fbs=").append(this.fbs)
                .append(']').toString();
    }

    public void validate() {
        if (marketLocationId == null) {
            throw new IllegalArgumentException("LocationMarketListItem.marketLocationId is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("LocationMarketListItem.name is required");
        }

        if (city == null) {
            throw new IllegalArgumentException("LocationMarketListItem.city is required");
        }

        if (timezone == null) {
            throw new IllegalArgumentException("LocationMarketListItem.timezone is required");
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

        private String marketLocationId;
        private String name;
        private LocationMarketLocationType locationType;
        private String city;
        private String addressTail;
        private String timezone;
        private LocationMarketFbo fbo;
        private LocationMarketFbs fbs;

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder locationType(LocationMarketLocationType value) {
            this.locationType = value;
            return this;
        }

        public Builder city(String value) {
            this.city = value;
            return this;
        }

        public Builder addressTail(String value) {
            this.addressTail = value;
            return this;
        }

        public Builder timezone(String value) {
            this.timezone = value;
            return this;
        }

        public Builder fbo(LocationMarketFbo value) {
            this.fbo = value;
            return this;
        }

        public Builder fbs(LocationMarketFbs value) {
            this.fbs = value;
            return this;
        }

        public LocationMarketListItem build() {
            return new LocationMarketListItem(marketLocationId, name, locationType, city, addressTail,
                    timezone, fbo, fbs);
        }
    }
}
