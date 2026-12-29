package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonCreateResponse {

    @JsonProperty("polygons")
    private final List<PolygonCreateResult> polygons;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonCreateResponse(@JsonProperty("polygons") List<PolygonCreateResult> polygons) {
        this.polygons = polygons;
    }

    public List<PolygonCreateResult> polygons() {
        return this.polygons;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonCreateResponse)) {
            return false;
        }
        PolygonCreateResponse other = (PolygonCreateResponse) obj;
        return java.util.Objects.equals(this.polygons, other.polygons);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.polygons);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonCreateResponse[")
                .append("polygons=").append(this.polygons)
                .append(']').toString();
    }

    public void validate() {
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

        private List<PolygonCreateResult> polygons;

        public Builder polygons(List<PolygonCreateResult> value) {
            this.polygons = value;
            return this;
        }

        public PolygonCreateResponse build() {
            return new PolygonCreateResponse(polygons);
        }
    }
}
