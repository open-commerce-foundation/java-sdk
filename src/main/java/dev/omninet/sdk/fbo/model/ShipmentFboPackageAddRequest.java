package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboPackageAddRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("idempotency_key")
    private final String idempotencyKey;
    @JsonProperty("packages")
    private final List<ShipmentFboPackageAddInput> packages;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboPackageAddRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("idempotency_key") String idempotencyKey,
            @JsonProperty("packages") List<ShipmentFboPackageAddInput> packages) {
        this.shipmentId = shipmentId;
        this.idempotencyKey = idempotencyKey;
        this.packages = packages;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public String idempotencyKey() {
        return this.idempotencyKey;
    }

    public List<ShipmentFboPackageAddInput> packages() {
        return this.packages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboPackageAddRequest)) {
            return false;
        }
        ShipmentFboPackageAddRequest other = (ShipmentFboPackageAddRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.idempotencyKey, other.idempotencyKey)
                && java.util.Objects.equals(this.packages, other.packages);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.idempotencyKey, this.packages);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboPackageAddRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", idempotencyKey=").append(this.idempotencyKey)
                .append(", packages=").append(this.packages)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentFboPackageAddRequest.shipmentId is required");
        }

        if (idempotencyKey == null) {
            throw new IllegalArgumentException("ShipmentFboPackageAddRequest.idempotencyKey is required");
        }

        if (packages == null) {
            throw new IllegalArgumentException("ShipmentFboPackageAddRequest.packages is required");
        }
        if (packages != null && packages.size() < 1) {
            throw new IllegalArgumentException("packages minItems 1");
        }
        if (packages != null) {
            for (var item2 : packages) {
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

        private String shipmentId;
        private String idempotencyKey;
        private List<ShipmentFboPackageAddInput> packages;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public Builder packages(List<ShipmentFboPackageAddInput> value) {
            this.packages = value;
            return this;
        }

        public ShipmentFboPackageAddRequest build() {
            return new ShipmentFboPackageAddRequest(shipmentId, idempotencyKey, packages);
        }
    }
}
