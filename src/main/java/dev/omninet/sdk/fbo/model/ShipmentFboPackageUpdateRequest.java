package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboPackageUpdateRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("idempotency_key")
    private final String idempotencyKey;
    @JsonProperty("packages_version")
    private final Long packagesVersion;
    @JsonProperty("packages")
    private final List<ShipmentFboPackageInput> packages;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboPackageUpdateRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("idempotency_key") String idempotencyKey,
            @JsonProperty("packages_version") Long packagesVersion,
            @JsonProperty("packages") List<ShipmentFboPackageInput> packages) {
        this.shipmentId = shipmentId;
        this.idempotencyKey = idempotencyKey;
        this.packagesVersion = packagesVersion;
        this.packages = packages;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public String idempotencyKey() {
        return this.idempotencyKey;
    }

    public Long packagesVersion() {
        return this.packagesVersion;
    }

    public List<ShipmentFboPackageInput> packages() {
        return this.packages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboPackageUpdateRequest)) {
            return false;
        }
        ShipmentFboPackageUpdateRequest other = (ShipmentFboPackageUpdateRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.idempotencyKey, other.idempotencyKey)
                && java.util.Objects.equals(this.packagesVersion, other.packagesVersion)
                && java.util.Objects.equals(this.packages, other.packages);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.idempotencyKey, this.packagesVersion,
                this.packages);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboPackageUpdateRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", idempotencyKey=").append(this.idempotencyKey)
                .append(", packagesVersion=").append(this.packagesVersion)
                .append(", packages=").append(this.packages)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentFboPackageUpdateRequest.shipmentId is required");
        }

        if (idempotencyKey == null) {
            throw new IllegalArgumentException("ShipmentFboPackageUpdateRequest.idempotencyKey is required");
        }

        if (packagesVersion == null) {
            throw new IllegalArgumentException("ShipmentFboPackageUpdateRequest.packagesVersion is required");
        }
        if (packagesVersion != null
                && BigDecimal.valueOf(packagesVersion.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("packagesVersion minimum 0");
        }

        if (packages == null) {
            throw new IllegalArgumentException("ShipmentFboPackageUpdateRequest.packages is required");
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
        private Long packagesVersion;
        private List<ShipmentFboPackageInput> packages;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public Builder packagesVersion(Long value) {
            this.packagesVersion = value;
            return this;
        }

        public Builder packages(List<ShipmentFboPackageInput> value) {
            this.packages = value;
            return this;
        }

        public ShipmentFboPackageUpdateRequest build() {
            return new ShipmentFboPackageUpdateRequest(shipmentId, idempotencyKey, packagesVersion, packages);
        }
    }
}
