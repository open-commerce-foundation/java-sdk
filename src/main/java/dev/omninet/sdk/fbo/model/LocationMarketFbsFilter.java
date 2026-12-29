package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketFbsFilter {

    @JsonProperty("is_active")
    private final Boolean isActive;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMarketFbsFilter(@JsonProperty("is_active") Boolean isActive) {
        this.isActive = isActive;
    }

    public Boolean isActive() {
        return this.isActive;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationMarketFbsFilter)) {
            return false;
        }
        LocationMarketFbsFilter other = (LocationMarketFbsFilter) obj;
        return java.util.Objects.equals(this.isActive, other.isActive);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.isActive);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMarketFbsFilter[")
                .append("isActive=").append(this.isActive)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean isActive;

        public Builder isActive(Boolean value) {
            this.isActive = value;
            return this;
        }

        public LocationMarketFbsFilter build() {
            return new LocationMarketFbsFilter(isActive);
        }
    }
}
