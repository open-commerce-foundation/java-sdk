package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonDeliveryOptionsCalculateRequest {

    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("polygon_id")
    private final String polygonId;
    @JsonProperty("idempotency_key")
    private final String idempotencyKey;
    @JsonProperty("destination")
    private final PolygonDeliveryOptionsCalculateDestination destination;
    @JsonProperty("items")
    private final List<PolygonDeliveryOptionsCalculateItem> items;
    @JsonProperty("order_total")
    private final BigDecimal orderTotal;
    @JsonProperty("currency")
    private final CommonCurrency currency;
    @JsonProperty("volume_weight")
    private final BigDecimal volumeWeight;
    @JsonProperty("weight")
    private final BigDecimal weight;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonDeliveryOptionsCalculateRequest(@JsonProperty("location_id") String locationId,
            @JsonProperty("polygon_id") String polygonId,
            @JsonProperty("idempotency_key") String idempotencyKey,
            @JsonProperty("destination") PolygonDeliveryOptionsCalculateDestination destination,
            @JsonProperty("items") List<PolygonDeliveryOptionsCalculateItem> items,
            @JsonProperty("order_total") BigDecimal orderTotal,
            @JsonProperty("currency") CommonCurrency currency,
            @JsonProperty("volume_weight") BigDecimal volumeWeight,
            @JsonProperty("weight") BigDecimal weight) {
        this.locationId = locationId;
        this.polygonId = polygonId;
        this.idempotencyKey = idempotencyKey;
        this.destination = destination;
        this.items = items;
        this.orderTotal = orderTotal;
        this.currency = currency;
        this.volumeWeight = volumeWeight;
        this.weight = weight;
    }

    public String locationId() {
        return this.locationId;
    }

    public String polygonId() {
        return this.polygonId;
    }

    public String idempotencyKey() {
        return this.idempotencyKey;
    }

    public PolygonDeliveryOptionsCalculateDestination destination() {
        return this.destination;
    }

    public List<PolygonDeliveryOptionsCalculateItem> items() {
        return this.items;
    }

    public BigDecimal orderTotal() {
        return this.orderTotal;
    }

    public CommonCurrency currency() {
        return this.currency;
    }

    public BigDecimal volumeWeight() {
        return this.volumeWeight;
    }

    public BigDecimal weight() {
        return this.weight;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonDeliveryOptionsCalculateRequest)) {
            return false;
        }
        PolygonDeliveryOptionsCalculateRequest other = (PolygonDeliveryOptionsCalculateRequest) obj;
        return java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.polygonId, other.polygonId)
                && java.util.Objects.equals(this.idempotencyKey, other.idempotencyKey)
                && java.util.Objects.equals(this.destination, other.destination)
                && java.util.Objects.equals(this.items, other.items)
                && java.util.Objects.equals(this.orderTotal, other.orderTotal)
                && java.util.Objects.equals(this.currency, other.currency)
                && java.util.Objects.equals(this.volumeWeight, other.volumeWeight)
                && java.util.Objects.equals(this.weight, other.weight);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locationId, this.polygonId, this.idempotencyKey, this.destination,
                this.items, this.orderTotal, this.currency, this.volumeWeight, this.weight);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonDeliveryOptionsCalculateRequest[")
                .append("locationId=").append(this.locationId)
                .append(", polygonId=").append(this.polygonId)
                .append(", idempotencyKey=").append(this.idempotencyKey)
                .append(", destination=").append(this.destination)
                .append(", items=").append(this.items)
                .append(", orderTotal=").append(this.orderTotal)
                .append(", currency=").append(this.currency)
                .append(", volumeWeight=").append(this.volumeWeight)
                .append(", weight=").append(this.weight)
                .append(']').toString();
    }

    public void validate() {
        if (locationId == null) {
            throw new IllegalArgumentException(
                    "PolygonDeliveryOptionsCalculateRequest.locationId is required");
        }

        if (idempotencyKey == null) {
            throw new IllegalArgumentException(
                    "PolygonDeliveryOptionsCalculateRequest.idempotencyKey is required");
        }

        if (destination == null) {
            throw new IllegalArgumentException(
                    "PolygonDeliveryOptionsCalculateRequest.destination is required");
        }
        if (destination != null) {
            destination.validate();
        }

        if (items == null) {
            throw new IllegalArgumentException("PolygonDeliveryOptionsCalculateRequest.items is required");
        }
        if (items != null) {
            for (var item2 : items) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (weight == null) {
            throw new IllegalArgumentException("PolygonDeliveryOptionsCalculateRequest.weight is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String locationId;
        private String polygonId;
        private String idempotencyKey;
        private PolygonDeliveryOptionsCalculateDestination destination;
        private List<PolygonDeliveryOptionsCalculateItem> items;
        private BigDecimal orderTotal;
        private CommonCurrency currency;
        private BigDecimal volumeWeight;
        private BigDecimal weight;

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public Builder polygonId(String value) {
            this.polygonId = value;
            return this;
        }

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public Builder destination(PolygonDeliveryOptionsCalculateDestination value) {
            this.destination = value;
            return this;
        }

        public Builder items(List<PolygonDeliveryOptionsCalculateItem> value) {
            this.items = value;
            return this;
        }

        public Builder orderTotal(BigDecimal value) {
            this.orderTotal = value;
            return this;
        }

        public Builder currency(CommonCurrency value) {
            this.currency = value;
            return this;
        }

        public Builder volumeWeight(BigDecimal value) {
            this.volumeWeight = value;
            return this;
        }

        public Builder weight(BigDecimal value) {
            this.weight = value;
            return this;
        }

        public PolygonDeliveryOptionsCalculateRequest build() {
            return new PolygonDeliveryOptionsCalculateRequest(locationId, polygonId, idempotencyKey,
                    destination, items, orderTotal, currency, volumeWeight, weight);
        }
    }
}
