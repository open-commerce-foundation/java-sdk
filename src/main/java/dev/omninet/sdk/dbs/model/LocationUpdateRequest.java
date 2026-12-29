package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationUpdateRequest {

    @JsonProperty("locations")
    private final List<LocationUpdateItem> locations;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationUpdateRequest(@JsonProperty("locations") List<LocationUpdateItem> locations) {
        this.locations = locations;
    }

    public List<LocationUpdateItem> locations() {
        return this.locations;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationUpdateRequest)) {
            return false;
        }
        LocationUpdateRequest other = (LocationUpdateRequest) obj;
        return java.util.Objects.equals(this.locations, other.locations);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locations);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationUpdateRequest[")
                .append("locations=").append(this.locations)
                .append(']').toString();
    }

    public void validate() {
        if (locations == null) {
            throw new IllegalArgumentException("LocationUpdateRequest.locations is required");
        }
        if (locations != null && locations.size() > 200) {
            throw new IllegalArgumentException("locations maxItems 200");
        }
        if (locations != null) {
            for (var item2 : locations) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<LocationUpdateItem> locations;

        public Builder locations(List<LocationUpdateItem> value) {
            this.locations = value;
            return this;
        }

        public LocationUpdateRequest build() {
            return new LocationUpdateRequest(locations);
        }
    }
}
