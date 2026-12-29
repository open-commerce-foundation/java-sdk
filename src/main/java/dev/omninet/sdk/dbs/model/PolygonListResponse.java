package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonListResponse {

    @JsonProperty("polygons")
    private final List<PolygonListItem> polygons;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonListResponse(@JsonProperty("polygons") List<PolygonListItem> polygons,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total) {
        this.polygons = polygons;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<PolygonListItem> polygons() {
        return this.polygons;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public Long total() {
        return this.total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonListResponse)) {
            return false;
        }
        PolygonListResponse other = (PolygonListResponse) obj;
        return java.util.Objects.equals(this.polygons, other.polygons)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.polygons, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonListResponse[")
                .append("polygons=").append(this.polygons)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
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

        private List<PolygonListItem> polygons;
        private String nextCursor;
        private Long total;

        public Builder polygons(List<PolygonListItem> value) {
            this.polygons = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public Builder total(Long value) {
            this.total = value;
            return this;
        }

        public PolygonListResponse build() {
            return new PolygonListResponse(polygons, nextCursor, total);
        }
    }
}
