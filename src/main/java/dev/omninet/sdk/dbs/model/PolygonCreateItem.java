package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonCreateItem {

    @JsonProperty("name")
    private final String name;
    @JsonProperty("coordinates")
    private final List<List<List<BigDecimal>>> coordinates;
    @JsonProperty("delivery_options")
    private final List<PolygonCreateDeliveryPrice> deliveryOptions;
    @JsonProperty("location_id")
    private final String locationId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonCreateItem(@JsonProperty("name") String name,
            @JsonProperty("coordinates") List<List<List<BigDecimal>>> coordinates,
            @JsonProperty("delivery_options") List<PolygonCreateDeliveryPrice> deliveryOptions,
            @JsonProperty("location_id") String locationId) {
        this.name = name;
        this.coordinates = coordinates;
        this.deliveryOptions = deliveryOptions;
        this.locationId = locationId;
    }

    public String name() {
        return this.name;
    }

    public List<List<List<BigDecimal>>> coordinates() {
        return this.coordinates;
    }

    public List<PolygonCreateDeliveryPrice> deliveryOptions() {
        return this.deliveryOptions;
    }

    public String locationId() {
        return this.locationId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonCreateItem)) {
            return false;
        }
        PolygonCreateItem other = (PolygonCreateItem) obj;
        return java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.coordinates, other.coordinates)
                && java.util.Objects.equals(this.deliveryOptions, other.deliveryOptions)
                && java.util.Objects.equals(this.locationId, other.locationId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.name, this.coordinates, this.deliveryOptions, this.locationId);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonCreateItem[")
                .append("name=").append(this.name)
                .append(", coordinates=").append(this.coordinates)
                .append(", deliveryOptions=").append(this.deliveryOptions)
                .append(", locationId=").append(this.locationId)
                .append(']').toString();
    }

    public void validate() {
        if (coordinates == null) {
            throw new IllegalArgumentException("PolygonCreateItem.coordinates is required");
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

        if (deliveryOptions == null) {
            throw new IllegalArgumentException("PolygonCreateItem.deliveryOptions is required");
        }
        if (deliveryOptions != null) {
            for (var item2 : deliveryOptions) {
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

        private String name;
        private List<List<List<BigDecimal>>> coordinates;
        private List<PolygonCreateDeliveryPrice> deliveryOptions;
        private String locationId;

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder coordinates(List<List<List<BigDecimal>>> value) {
            this.coordinates = value;
            return this;
        }

        public Builder deliveryOptions(List<PolygonCreateDeliveryPrice> value) {
            this.deliveryOptions = value;
            return this;
        }

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public PolygonCreateItem build() {
            return new PolygonCreateItem(name, coordinates, deliveryOptions, locationId);
        }
    }
}
