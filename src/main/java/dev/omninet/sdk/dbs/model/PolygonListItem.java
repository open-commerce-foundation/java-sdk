package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonListItem {

    @JsonProperty("polygon_id")
    private final String polygonId;
    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("status")
    private final PolygonStatus status;
    @JsonProperty("issue")
    private final PolygonIssue issue;
    @JsonProperty("delivery_options")
    private final List<PolygonListDeliveryPrice> deliveryOptions;
    @JsonProperty("coordinates")
    private final List<List<List<BigDecimal>>> coordinates;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonListItem(@JsonProperty("polygon_id") String polygonId,
            @JsonProperty("location_id") String locationId,
            @JsonProperty("name") String name,
            @JsonProperty("status") PolygonStatus status,
            @JsonProperty("issue") PolygonIssue issue,
            @JsonProperty("delivery_options") List<PolygonListDeliveryPrice> deliveryOptions,
            @JsonProperty("coordinates") List<List<List<BigDecimal>>> coordinates) {
        this.polygonId = polygonId;
        this.locationId = locationId;
        this.name = name;
        this.status = status;
        this.issue = issue;
        this.deliveryOptions = deliveryOptions;
        this.coordinates = coordinates;
    }

    public String polygonId() {
        return this.polygonId;
    }

    public String locationId() {
        return this.locationId;
    }

    public String name() {
        return this.name;
    }

    public PolygonStatus status() {
        return this.status;
    }

    public PolygonIssue issue() {
        return this.issue;
    }

    public List<PolygonListDeliveryPrice> deliveryOptions() {
        return this.deliveryOptions;
    }

    public List<List<List<BigDecimal>>> coordinates() {
        return this.coordinates;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonListItem)) {
            return false;
        }
        PolygonListItem other = (PolygonListItem) obj;
        return java.util.Objects.equals(this.polygonId, other.polygonId)
                && java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.issue, other.issue)
                && java.util.Objects.equals(this.deliveryOptions, other.deliveryOptions)
                && java.util.Objects.equals(this.coordinates, other.coordinates);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.polygonId, this.locationId, this.name, this.status, this.issue,
                this.deliveryOptions, this.coordinates);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonListItem[")
                .append("polygonId=").append(this.polygonId)
                .append(", locationId=").append(this.locationId)
                .append(", name=").append(this.name)
                .append(", status=").append(this.status)
                .append(", issue=").append(this.issue)
                .append(", deliveryOptions=").append(this.deliveryOptions)
                .append(", coordinates=").append(this.coordinates)
                .append(']').toString();
    }

    public void validate() {
        if (polygonId == null) {
            throw new IllegalArgumentException("PolygonListItem.polygonId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("PolygonListItem.status is required");
        }

        if (issue != null) {
            issue.validate();
        }

        if (deliveryOptions == null) {
            throw new IllegalArgumentException("PolygonListItem.deliveryOptions is required");
        }
        if (deliveryOptions != null) {
            for (var item2 : deliveryOptions) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (coordinates == null) {
            throw new IllegalArgumentException("PolygonListItem.coordinates is required");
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
        private String locationId;
        private String name;
        private PolygonStatus status;
        private PolygonIssue issue;
        private List<PolygonListDeliveryPrice> deliveryOptions;
        private List<List<List<BigDecimal>>> coordinates;

        public Builder polygonId(String value) {
            this.polygonId = value;
            return this;
        }

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder status(PolygonStatus value) {
            this.status = value;
            return this;
        }

        public Builder issue(PolygonIssue value) {
            this.issue = value;
            return this;
        }

        public Builder deliveryOptions(List<PolygonListDeliveryPrice> value) {
            this.deliveryOptions = value;
            return this;
        }

        public Builder coordinates(List<List<List<BigDecimal>>> value) {
            this.coordinates = value;
            return this;
        }

        public PolygonListItem build() {
            return new PolygonListItem(polygonId, locationId, name, status, issue, deliveryOptions,
                    coordinates);
        }
    }
}
