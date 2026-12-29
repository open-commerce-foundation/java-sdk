package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboCreateRequest {

    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("items")
    private final List<ShipmentFboItemInput> items;
    @JsonProperty("idempotency_key")
    private final String idempotencyKey;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboCreateRequest(@JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("items") List<ShipmentFboItemInput> items,
            @JsonProperty("idempotency_key") String idempotencyKey) {
        this.marketLocationId = marketLocationId;
        this.items = items;
        this.idempotencyKey = idempotencyKey;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public List<ShipmentFboItemInput> items() {
        return this.items;
    }

    public String idempotencyKey() {
        return this.idempotencyKey;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboCreateRequest)) {
            return false;
        }
        ShipmentFboCreateRequest other = (ShipmentFboCreateRequest) obj;
        return java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.items, other.items)
                && java.util.Objects.equals(this.idempotencyKey, other.idempotencyKey);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.marketLocationId, this.items, this.idempotencyKey);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboCreateRequest[")
                .append("marketLocationId=").append(this.marketLocationId)
                .append(", items=").append(this.items)
                .append(", idempotencyKey=").append(this.idempotencyKey)
                .append(']').toString();
    }

    public void validate() {
        if (marketLocationId == null) {
            throw new IllegalArgumentException("ShipmentFboCreateRequest.marketLocationId is required");
        }

        if (items == null) {
            throw new IllegalArgumentException("ShipmentFboCreateRequest.items is required");
        }
        if (items != null && items.size() < 1) {
            throw new IllegalArgumentException("items minItems 1");
        }
        if (items != null) {
            for (var item2 : items) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (idempotencyKey == null) {
            throw new IllegalArgumentException("ShipmentFboCreateRequest.idempotencyKey is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String marketLocationId;
        private List<ShipmentFboItemInput> items;
        private String idempotencyKey;

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder items(List<ShipmentFboItemInput> value) {
            this.items = value;
            return this;
        }

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public ShipmentFboCreateRequest build() {
            return new ShipmentFboCreateRequest(marketLocationId, items, idempotencyKey);
        }
    }
}
