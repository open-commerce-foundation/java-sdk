package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonCreateRequest {

    @JsonProperty("polygons")
    private final List<PolygonCreateItem> polygons;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonCreateRequest(@JsonProperty("polygons") List<PolygonCreateItem> polygons) {
        this.polygons = polygons;
    }

    public List<PolygonCreateItem> polygons() {
        return this.polygons;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonCreateRequest)) {
            return false;
        }
        PolygonCreateRequest other = (PolygonCreateRequest) obj;
        return java.util.Objects.equals(this.polygons, other.polygons);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.polygons);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonCreateRequest[")
                .append("polygons=").append(this.polygons)
                .append(']').toString();
    }

    public void validate() {
        if (polygons == null) {
            throw new IllegalArgumentException("PolygonCreateRequest.polygons is required");
        }
        if (polygons != null && polygons.size() > 200) {
            throw new IllegalArgumentException("polygons maxItems 200");
        }
        if (polygons != null) {
            for (var item2 : polygons) {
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

        private List<PolygonCreateItem> polygons;

        public Builder polygons(List<PolygonCreateItem> value) {
            this.polygons = value;
            return this;
        }

        public PolygonCreateRequest build() {
            return new PolygonCreateRequest(polygons);
        }
    }
}
