package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationUpdateResponse {

    @JsonProperty("locations")
    private final List<LocationMutationItemResult> locations;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationUpdateResponse(@JsonProperty("locations") List<LocationMutationItemResult> locations) {
        this.locations = locations;
    }

    public List<LocationMutationItemResult> locations() {
        return this.locations;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationUpdateResponse)) {
            return false;
        }
        LocationUpdateResponse other = (LocationUpdateResponse) obj;
        return java.util.Objects.equals(this.locations, other.locations);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locations);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationUpdateResponse[")
                .append("locations=").append(this.locations)
                .append(']').toString();
    }

    public void validate() {
        if (locations == null) {
            throw new IllegalArgumentException("LocationUpdateResponse.locations is required");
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

        private List<LocationMutationItemResult> locations;

        public Builder locations(List<LocationMutationItemResult> value) {
            this.locations = value;
            return this;
        }

        public LocationUpdateResponse build() {
            return new LocationUpdateResponse(locations);
        }
    }
}
