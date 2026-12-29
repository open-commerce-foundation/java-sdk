package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonBindRequest {

    @JsonProperty("polygon_id")
    private final String polygonId;
    @JsonProperty("location_id")
    private final String locationId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonBindRequest(@JsonProperty("polygon_id") String polygonId,
            @JsonProperty("location_id") String locationId) {
        this.polygonId = polygonId;
        this.locationId = locationId;
    }

    public String polygonId() {
        return this.polygonId;
    }

    public String locationId() {
        return this.locationId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonBindRequest)) {
            return false;
        }
        PolygonBindRequest other = (PolygonBindRequest) obj;
        return java.util.Objects.equals(this.polygonId, other.polygonId)
                && java.util.Objects.equals(this.locationId, other.locationId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.polygonId, this.locationId);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonBindRequest[")
                .append("polygonId=").append(this.polygonId)
                .append(", locationId=").append(this.locationId)
                .append(']').toString();
    }

    public void validate() {
        if (polygonId == null) {
            throw new IllegalArgumentException("PolygonBindRequest.polygonId is required");
        }

        if (locationId == null) {
            throw new IllegalArgumentException("PolygonBindRequest.locationId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String polygonId;
        private String locationId;

        public Builder polygonId(String value) {
            this.polygonId = value;
            return this;
        }

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public PolygonBindRequest build() {
            return new PolygonBindRequest(polygonId, locationId);
        }
    }
}
