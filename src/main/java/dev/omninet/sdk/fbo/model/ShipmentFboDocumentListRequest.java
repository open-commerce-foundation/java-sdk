package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboDocumentListRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("types")
    private final List<ShipmentFboDocumentType> types;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboDocumentListRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("types") List<ShipmentFboDocumentType> types) {
        this.shipmentId = shipmentId;
        this.types = types;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public List<ShipmentFboDocumentType> types() {
        return this.types;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboDocumentListRequest)) {
            return false;
        }
        ShipmentFboDocumentListRequest other = (ShipmentFboDocumentListRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.types, other.types);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.types);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboDocumentListRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", types=").append(this.types)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentFboDocumentListRequest.shipmentId is required");
        }

        if (types != null && new java.util.HashSet<>(types).size() != types.size()) {
            throw new IllegalArgumentException("types must contain unique items");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;
        private List<ShipmentFboDocumentType> types;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder types(List<ShipmentFboDocumentType> value) {
            this.types = value;
            return this;
        }

        public ShipmentFboDocumentListRequest build() {
            return new ShipmentFboDocumentListRequest(shipmentId, types);
        }
    }
}
