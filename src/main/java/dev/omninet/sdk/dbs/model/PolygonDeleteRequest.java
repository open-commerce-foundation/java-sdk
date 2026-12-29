package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonDeleteRequest {

    @JsonProperty("polygon_id")
    private final String polygonId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonDeleteRequest(@JsonProperty("polygon_id") String polygonId) {
        this.polygonId = polygonId;
    }

    public String polygonId() {
        return this.polygonId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonDeleteRequest)) {
            return false;
        }
        PolygonDeleteRequest other = (PolygonDeleteRequest) obj;
        return java.util.Objects.equals(this.polygonId, other.polygonId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.polygonId);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonDeleteRequest[")
                .append("polygonId=").append(this.polygonId)
                .append(']').toString();
    }

    public void validate() {
        if (polygonId == null) {
            throw new IllegalArgumentException("PolygonDeleteRequest.polygonId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String polygonId;

        public Builder polygonId(String value) {
            this.polygonId = value;
            return this;
        }

        public PolygonDeleteRequest build() {
            return new PolygonDeleteRequest(polygonId);
        }
    }
}
