package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonCoordinatesUpdateRequest {

    @JsonProperty("polygon_id")
    private final String polygonId;
    @JsonProperty("coordinates")
    private final List<List<List<BigDecimal>>> coordinates;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonCoordinatesUpdateRequest(@JsonProperty("polygon_id") String polygonId,
            @JsonProperty("coordinates") List<List<List<BigDecimal>>> coordinates) {
        this.polygonId = polygonId;
        this.coordinates = coordinates;
    }

    public String polygonId() {
        return this.polygonId;
    }

    public List<List<List<BigDecimal>>> coordinates() {
        return this.coordinates;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonCoordinatesUpdateRequest)) {
            return false;
        }
        PolygonCoordinatesUpdateRequest other = (PolygonCoordinatesUpdateRequest) obj;
        return java.util.Objects.equals(this.polygonId, other.polygonId)
                && java.util.Objects.equals(this.coordinates, other.coordinates);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.polygonId, this.coordinates);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonCoordinatesUpdateRequest[")
                .append("polygonId=").append(this.polygonId)
                .append(", coordinates=").append(this.coordinates)
                .append(']').toString();
    }

    public void validate() {
        if (polygonId == null) {
            throw new IllegalArgumentException("PolygonCoordinatesUpdateRequest.polygonId is required");
        }

        if (coordinates == null) {
            throw new IllegalArgumentException("PolygonCoordinatesUpdateRequest.coordinates is required");
        }
        if (coordinates != null) {
            for (var item2 : coordinates) {
                if (item2 != null && item2.size() < 4) {
                    throw new IllegalArgumentException("item2 minItems 4");
                }
                if (item2 != null) {
                    for (var item3 : item2) {
                        if (item3 != null && item3.size() < 2) {
                            throw new IllegalArgumentException("item3 minItems 2");
                        }
                        if (item3 != null && item3.size() > 3) {
                            throw new IllegalArgumentException("item3 maxItems 3");
                        }
                    }
                }
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String polygonId;
        private List<List<List<BigDecimal>>> coordinates;

        public Builder polygonId(String value) {
            this.polygonId = value;
            return this;
        }

        public Builder coordinates(List<List<List<BigDecimal>>> value) {
            this.coordinates = value;
            return this;
        }

        public PolygonCoordinatesUpdateRequest build() {
            return new PolygonCoordinatesUpdateRequest(polygonId, coordinates);
        }
    }
}
