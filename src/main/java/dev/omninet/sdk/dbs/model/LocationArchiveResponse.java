package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationArchiveResponse {

    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("errors")
    private final List<LocationArchiveFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationArchiveResponse(@JsonProperty("location_id") String locationId,
            @JsonProperty("errors") List<LocationArchiveFieldError> errors) {
        this.locationId = locationId;
        this.errors = errors;
    }

    public String locationId() {
        return this.locationId;
    }

    public List<LocationArchiveFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationArchiveResponse)) {
            return false;
        }
        LocationArchiveResponse other = (LocationArchiveResponse) obj;
        return java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locationId, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationArchiveResponse[")
                .append("locationId=").append(this.locationId)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (locationId == null) {
            throw new IllegalArgumentException("LocationArchiveResponse.locationId is required");
        }

        if (errors != null) {
            for (var item2 : errors) {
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

        private String locationId;
        private List<LocationArchiveFieldError> errors;

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public Builder errors(List<LocationArchiveFieldError> value) {
            this.errors = value;
            return this;
        }

        public LocationArchiveResponse build() {
            return new LocationArchiveResponse(locationId, errors);
        }
    }
}
