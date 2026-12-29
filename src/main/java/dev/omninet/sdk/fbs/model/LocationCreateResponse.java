package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationCreateResponse {

    @JsonProperty("locations")
    private final List<LocationCreateMutationItemResult> locations;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationCreateResponse(
            @JsonProperty("locations") List<LocationCreateMutationItemResult> locations) {
        this.locations = locations;
    }

    public List<LocationCreateMutationItemResult> locations() {
        return this.locations;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationCreateResponse)) {
            return false;
        }
        LocationCreateResponse other = (LocationCreateResponse) obj;
        return java.util.Objects.equals(this.locations, other.locations);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locations);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationCreateResponse[")
                .append("locations=").append(this.locations)
                .append(']').toString();
    }

    public void validate() {
        if (locations == null) {
            throw new IllegalArgumentException("LocationCreateResponse.locations is required");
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

        private List<LocationCreateMutationItemResult> locations;

        public Builder locations(List<LocationCreateMutationItemResult> value) {
            this.locations = value;
            return this;
        }

        public LocationCreateResponse build() {
            return new LocationCreateResponse(locations);
        }
    }
}
