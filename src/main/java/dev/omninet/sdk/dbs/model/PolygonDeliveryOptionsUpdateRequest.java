package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonDeliveryOptionsUpdateRequest {

    @JsonProperty("polygon_id")
    private final String polygonId;
    @JsonProperty("delivery_options")
    private final List<PolygonDeliveryPrice> deliveryOptions;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonDeliveryOptionsUpdateRequest(@JsonProperty("polygon_id") String polygonId,
            @JsonProperty("delivery_options") List<PolygonDeliveryPrice> deliveryOptions) {
        this.polygonId = polygonId;
        this.deliveryOptions = deliveryOptions;
    }

    public String polygonId() {
        return this.polygonId;
    }

    public List<PolygonDeliveryPrice> deliveryOptions() {
        return this.deliveryOptions;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonDeliveryOptionsUpdateRequest)) {
            return false;
        }
        PolygonDeliveryOptionsUpdateRequest other = (PolygonDeliveryOptionsUpdateRequest) obj;
        return java.util.Objects.equals(this.polygonId, other.polygonId)
                && java.util.Objects.equals(this.deliveryOptions, other.deliveryOptions);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.polygonId, this.deliveryOptions);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonDeliveryOptionsUpdateRequest[")
                .append("polygonId=").append(this.polygonId)
                .append(", deliveryOptions=").append(this.deliveryOptions)
                .append(']').toString();
    }

    public void validate() {
        if (polygonId == null) {
            throw new IllegalArgumentException("PolygonDeliveryOptionsUpdateRequest.polygonId is required");
        }

        if (deliveryOptions == null) {
            throw new IllegalArgumentException(
                    "PolygonDeliveryOptionsUpdateRequest.deliveryOptions is required");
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

        private String polygonId;
        private List<PolygonDeliveryPrice> deliveryOptions;

        public Builder polygonId(String value) {
            this.polygonId = value;
            return this;
        }

        public Builder deliveryOptions(List<PolygonDeliveryPrice> value) {
            this.deliveryOptions = value;
            return this;
        }

        public PolygonDeliveryOptionsUpdateRequest build() {
            return new PolygonDeliveryOptionsUpdateRequest(polygonId, deliveryOptions);
        }
    }
}
