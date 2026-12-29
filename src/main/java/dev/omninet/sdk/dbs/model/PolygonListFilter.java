package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonListFilter {

    @JsonProperty("location_id")
    private final List<String> locationId;
    @JsonProperty("polygon_id")
    private final List<String> polygonId;
    @JsonProperty("status")
    private final List<PolygonStatus> status;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonListFilter(@JsonProperty("location_id") List<String> locationId,
            @JsonProperty("polygon_id") List<String> polygonId,
            @JsonProperty("status") List<PolygonStatus> status) {
        this.locationId = locationId;
        this.polygonId = polygonId;
        this.status = status;
    }

    public List<String> locationId() {
        return this.locationId;
    }

    public List<String> polygonId() {
        return this.polygonId;
    }

    public List<PolygonStatus> status() {
        return this.status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonListFilter)) {
            return false;
        }
        PolygonListFilter other = (PolygonListFilter) obj;
        return java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.polygonId, other.polygonId)
                && java.util.Objects.equals(this.status, other.status);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locationId, this.polygonId, this.status);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonListFilter[")
                .append("locationId=").append(this.locationId)
                .append(", polygonId=").append(this.polygonId)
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
        private List<String> polygonId;
        private List<PolygonStatus> status;

        public Builder locationId(List<String> value) {
            this.locationId = value;
            return this;
        }

        public Builder polygonId(List<String> value) {
            this.polygonId = value;
            return this;
        }

        public Builder status(List<PolygonStatus> value) {
            this.status = value;
            return this;
        }

        public PolygonListFilter build() {
            return new PolygonListFilter(locationId, polygonId, status);
        }
    }
}
