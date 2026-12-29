package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentCreateRequest {

    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("shipment_date")
    private final String shipmentDate;
    @JsonProperty("packages")
    private final List<OrdersFbsShipmentCreatePackageItem> packages;
    @JsonProperty("idempotency_key")
    private final String idempotencyKey;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentCreateRequest(@JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("shipment_date") String shipmentDate,
            @JsonProperty("packages") List<OrdersFbsShipmentCreatePackageItem> packages,
            @JsonProperty("idempotency_key") String idempotencyKey) {
        this.marketLocationId = marketLocationId;
        this.shipmentDate = shipmentDate;
        this.packages = packages;
        this.idempotencyKey = idempotencyKey;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public String shipmentDate() {
        return this.shipmentDate;
    }

    public List<OrdersFbsShipmentCreatePackageItem> packages() {
        return this.packages;
    }

    public String idempotencyKey() {
        return this.idempotencyKey;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentCreateRequest)) {
            return false;
        }
        OrdersFbsShipmentCreateRequest other = (OrdersFbsShipmentCreateRequest) obj;
        return java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.shipmentDate, other.shipmentDate)
                && java.util.Objects.equals(this.packages, other.packages)
                && java.util.Objects.equals(this.idempotencyKey, other.idempotencyKey);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.marketLocationId, this.shipmentDate, this.packages,
                this.idempotencyKey);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentCreateRequest[")
                .append("marketLocationId=").append(this.marketLocationId)
                .append(", shipmentDate=").append(this.shipmentDate)
                .append(", packages=").append(this.packages)
                .append(", idempotencyKey=").append(this.idempotencyKey)
                .append(']').toString();
    }

    public void validate() {
        if (packages != null) {
            for (var item2 : packages) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (idempotencyKey == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentCreateRequest.idempotencyKey is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String marketLocationId;
        private String shipmentDate;
        private List<OrdersFbsShipmentCreatePackageItem> packages;
        private String idempotencyKey;

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder shipmentDate(String value) {
            this.shipmentDate = value;
            return this;
        }

        public Builder packages(List<OrdersFbsShipmentCreatePackageItem> value) {
            this.packages = value;
            return this;
        }

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public OrdersFbsShipmentCreateRequest build() {
            return new OrdersFbsShipmentCreateRequest(marketLocationId, shipmentDate, packages,
                    idempotencyKey);
        }
    }
}
