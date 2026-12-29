package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationArchiveRequest {

    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("archive")
    private final Boolean archive;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationArchiveRequest(@JsonProperty("location_id") String locationId,
            @JsonProperty("archive") Boolean archive) {
        this.locationId = locationId;
        this.archive = archive;
    }

    public String locationId() {
        return this.locationId;
    }

    public Boolean archive() {
        return this.archive;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationArchiveRequest)) {
            return false;
        }
        LocationArchiveRequest other = (LocationArchiveRequest) obj;
        return java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.archive, other.archive);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locationId, this.archive);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationArchiveRequest[")
                .append("locationId=").append(this.locationId)
                .append(", archive=").append(this.archive)
                .append(']').toString();
    }

    public void validate() {
        if (locationId == null) {
            throw new IllegalArgumentException("LocationArchiveRequest.locationId is required");
        }

        if (archive == null) {
            throw new IllegalArgumentException("LocationArchiveRequest.archive is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String locationId;
        private Boolean archive;

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public Builder archive(Boolean value) {
            this.archive = value;
            return this;
        }

        public LocationArchiveRequest build() {
            return new LocationArchiveRequest(locationId, archive);
        }
    }
}
