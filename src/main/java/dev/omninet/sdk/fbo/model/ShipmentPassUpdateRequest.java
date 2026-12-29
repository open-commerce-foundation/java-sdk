package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentPassUpdateRequest {

    @JsonProperty("shipment_ids")
    private final List<String> shipmentIds;
    @JsonProperty("pass")
    private final ShipmentFboPass pass;
    @JsonProperty("idempotency_key")
    private final String idempotencyKey;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentPassUpdateRequest(@JsonProperty("shipment_ids") List<String> shipmentIds,
            @JsonProperty("pass") ShipmentFboPass pass,
            @JsonProperty("idempotency_key") String idempotencyKey) {
        this.shipmentIds = shipmentIds;
        this.pass = pass;
        this.idempotencyKey = idempotencyKey;
    }

    public List<String> shipmentIds() {
        return this.shipmentIds;
    }

    public ShipmentFboPass pass() {
        return this.pass;
    }

    public String idempotencyKey() {
        return this.idempotencyKey;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentPassUpdateRequest)) {
            return false;
        }
        ShipmentPassUpdateRequest other = (ShipmentPassUpdateRequest) obj;
        return java.util.Objects.equals(this.shipmentIds, other.shipmentIds)
                && java.util.Objects.equals(this.pass, other.pass)
                && java.util.Objects.equals(this.idempotencyKey, other.idempotencyKey);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentIds, this.pass, this.idempotencyKey);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentPassUpdateRequest[")
                .append("shipmentIds=").append(this.shipmentIds)
                .append(", pass=").append(this.pass)
                .append(", idempotencyKey=").append(this.idempotencyKey)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentIds == null) {
            throw new IllegalArgumentException("ShipmentPassUpdateRequest.shipmentIds is required");
        }
        if (shipmentIds != null && shipmentIds.size() < 1) {
            throw new IllegalArgumentException("shipmentIds minItems 1");
        }
        if (shipmentIds != null && shipmentIds.size() > 50) {
            throw new IllegalArgumentException("shipmentIds maxItems 50");
        }
        if (shipmentIds != null && new java.util.HashSet<>(shipmentIds).size() != shipmentIds.size()) {
            throw new IllegalArgumentException("shipmentIds must contain unique items");
        }

        if (pass == null) {
            throw new IllegalArgumentException("ShipmentPassUpdateRequest.pass is required");
        }
        if (pass != null) {
            pass.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> shipmentIds;
        private ShipmentFboPass pass;
        private String idempotencyKey;

        public Builder shipmentIds(List<String> value) {
            this.shipmentIds = value;
            return this;
        }

        public Builder pass(ShipmentFboPass value) {
            this.pass = value;
            return this;
        }

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public ShipmentPassUpdateRequest build() {
            return new ShipmentPassUpdateRequest(shipmentIds, pass, idempotencyKey);
        }
    }
}
