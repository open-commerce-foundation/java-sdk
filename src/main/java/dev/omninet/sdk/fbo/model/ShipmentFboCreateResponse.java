package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboCreateResponse {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("items_version")
    private final Long itemsVersion;
    @JsonProperty("packages_version")
    private final Long packagesVersion;
    @JsonProperty("errors")
    private final List<ShipmentCreateFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboCreateResponse(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("items_version") Long itemsVersion,
            @JsonProperty("packages_version") Long packagesVersion,
            @JsonProperty("errors") List<ShipmentCreateFieldError> errors) {
        this.shipmentId = shipmentId;
        this.itemsVersion = itemsVersion;
        this.packagesVersion = packagesVersion;
        this.errors = errors;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public Long itemsVersion() {
        return this.itemsVersion;
    }

    public Long packagesVersion() {
        return this.packagesVersion;
    }

    public List<ShipmentCreateFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboCreateResponse)) {
            return false;
        }
        ShipmentFboCreateResponse other = (ShipmentFboCreateResponse) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.itemsVersion, other.itemsVersion)
                && java.util.Objects.equals(this.packagesVersion, other.packagesVersion)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.itemsVersion, this.packagesVersion, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboCreateResponse[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", itemsVersion=").append(this.itemsVersion)
                .append(", packagesVersion=").append(this.packagesVersion)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");
    private static final BigDecimal BOUND_1 = new BigDecimal("0");

    public void validate() {
        if (itemsVersion != null && BigDecimal.valueOf(itemsVersion.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("itemsVersion minimum 0");
        }

        if (packagesVersion != null
                && BigDecimal.valueOf(packagesVersion.longValue()).compareTo(BOUND_1) < 0) {
            throw new IllegalArgumentException("packagesVersion minimum 0");
        }

        if (errors != null) {
            for (var item2 : errors) {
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
        private Long itemsVersion;
        private Long packagesVersion;
        private List<ShipmentCreateFieldError> errors;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder itemsVersion(Long value) {
            this.itemsVersion = value;
            return this;
        }

        public Builder packagesVersion(Long value) {
            this.packagesVersion = value;
            return this;
        }

        public Builder errors(List<ShipmentCreateFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentFboCreateResponse build() {
            return new ShipmentFboCreateResponse(shipmentId, itemsVersion, packagesVersion, errors);
        }
    }
}
