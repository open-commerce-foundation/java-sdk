package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationListFilter {

    @JsonProperty("location_id")
    private final List<String> locationId;
    @JsonProperty("location_types")
    private final List<LocationType> locationTypes;
    @JsonProperty("status")
    private final List<LocationStatus> status;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationListFilter(@JsonProperty("location_id") List<String> locationId,
            @JsonProperty("location_types") List<LocationType> locationTypes,
            @JsonProperty("status") List<LocationStatus> status) {
        this.locationId = locationId;
        this.locationTypes = locationTypes;
        this.status = status;
    }

    public List<String> locationId() {
        return this.locationId;
    }

    public List<LocationType> locationTypes() {
        return this.locationTypes;
    }

    public List<LocationStatus> status() {
        return this.status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationListFilter)) {
            return false;
        }
        LocationListFilter other = (LocationListFilter) obj;
        return java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.locationTypes, other.locationTypes)
                && java.util.Objects.equals(this.status, other.status);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locationId, this.locationTypes, this.status);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationListFilter[")
                .append("locationId=").append(this.locationId)
                .append(", locationTypes=").append(this.locationTypes)
                .append(", status=").append(this.status)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> locationId;
        private List<LocationType> locationTypes;
        private List<LocationStatus> status;

        public Builder locationId(List<String> value) {
            this.locationId = value;
            return this;
        }

        public Builder locationTypes(List<LocationType> value) {
            this.locationTypes = value;
            return this;
        }

        public Builder status(List<LocationStatus> value) {
            this.status = value;
            return this;
        }

        public LocationListFilter build() {
            return new LocationListFilter(locationId, locationTypes, status);
        }
    }
}
