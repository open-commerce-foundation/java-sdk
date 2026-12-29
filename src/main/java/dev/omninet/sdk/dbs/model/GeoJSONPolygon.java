package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class GeoJSONPolygon {

    @JsonProperty("type")
    private final GeoJSONPolygonTypeValue type;
    @JsonProperty("coordinates")
    private final List<List<List<BigDecimal>>> coordinates;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public GeoJSONPolygon(@JsonProperty("type") GeoJSONPolygonTypeValue type,
            @JsonProperty("coordinates") List<List<List<BigDecimal>>> coordinates) {
        this.type = type;
        this.coordinates = coordinates;
    }

    public GeoJSONPolygonTypeValue type() {
        return this.type;
    }

    public List<List<List<BigDecimal>>> coordinates() {
        return this.coordinates;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeoJSONPolygon)) {
            return false;
        }
        GeoJSONPolygon other = (GeoJSONPolygon) obj;
        return java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.coordinates, other.coordinates);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.type, this.coordinates);
    }

    @Override
    public String toString() {
        return new StringBuilder("GeoJSONPolygon[")
                .append("type=").append(this.type)
                .append(", coordinates=").append(this.coordinates)
                .append(']').toString();
    }

    public void validate() {
        if (type == null) {
            throw new IllegalArgumentException("GeoJSONPolygon.type is required");
        }

        if (coordinates == null) {
            throw new IllegalArgumentException("GeoJSONPolygon.coordinates is required");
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

        private GeoJSONPolygonTypeValue type;
        private List<List<List<BigDecimal>>> coordinates;

        public Builder type(GeoJSONPolygonTypeValue value) {
            this.type = value;
            return this;
        }

        public Builder coordinates(List<List<List<BigDecimal>>> value) {
            this.coordinates = value;
            return this;
        }

        public GeoJSONPolygon build() {
            return new GeoJSONPolygon(type, coordinates);
        }
    }
}
