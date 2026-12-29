package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationCreateRequest {

    @JsonProperty("locations")
    private final List<LocationCreateItem> locations;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationCreateRequest(@JsonProperty("locations") List<LocationCreateItem> locations) {
        this.locations = locations;
    }

    public List<LocationCreateItem> locations() {
        return this.locations;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationCreateRequest)) {
            return false;
        }
        LocationCreateRequest other = (LocationCreateRequest) obj;
        return java.util.Objects.equals(this.locations, other.locations);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locations);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationCreateRequest[")
                .append("locations=").append(this.locations)
                .append(']').toString();
    }

    public void validate() {
        if (locations == null) {
            throw new IllegalArgumentException("LocationCreateRequest.locations is required");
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

        private List<LocationCreateItem> locations;

        public Builder locations(List<LocationCreateItem> value) {
            this.locations = value;
            return this;
        }

        public LocationCreateRequest build() {
            return new LocationCreateRequest(locations);
        }
    }
}
