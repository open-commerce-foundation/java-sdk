package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboUpdateResponse {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("items_version")
    private final Long itemsVersion;
    @JsonProperty("shipment_date")
    private final String shipmentDate;
    @JsonProperty("items")
    private final List<ShipmentFboItem> items;
    @JsonProperty("errors")
    private final List<ShipmentUpdateFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboUpdateResponse(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("items_version") Long itemsVersion,
            @JsonProperty("shipment_date") String shipmentDate,
            @JsonProperty("items") List<ShipmentFboItem> items,
            @JsonProperty("errors") List<ShipmentUpdateFieldError> errors) {
        this.shipmentId = shipmentId;
        this.itemsVersion = itemsVersion;
        this.shipmentDate = shipmentDate;
        this.items = items;
        this.errors = errors;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public Long itemsVersion() {
        return this.itemsVersion;
    }

    public String shipmentDate() {
        return this.shipmentDate;
    }

    public List<ShipmentFboItem> items() {
        return this.items;
    }

    public List<ShipmentUpdateFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboUpdateResponse)) {
            return false;
        }
        ShipmentFboUpdateResponse other = (ShipmentFboUpdateResponse) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.itemsVersion, other.itemsVersion)
                && java.util.Objects.equals(this.shipmentDate, other.shipmentDate)
                && java.util.Objects.equals(this.items, other.items)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.itemsVersion, this.shipmentDate, this.items,
                this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboUpdateResponse[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", itemsVersion=").append(this.itemsVersion)
                .append(", shipmentDate=").append(this.shipmentDate)
                .append(", items=").append(this.items)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("ShipmentFboUpdateResponse.shipmentId is required");
        }

        if (itemsVersion != null && BigDecimal.valueOf(itemsVersion.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("itemsVersion minimum 0");
        }

        if (items != null) {
            for (var item2 : items) {
                if (item2 != null) {
                    item2.validate();
                }
            }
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
        private String shipmentDate;
        private List<ShipmentFboItem> items;
        private List<ShipmentUpdateFieldError> errors;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder itemsVersion(Long value) {
            this.itemsVersion = value;
            return this;
        }

        public Builder shipmentDate(String value) {
            this.shipmentDate = value;
            return this;
        }

        public Builder items(List<ShipmentFboItem> value) {
            this.items = value;
            return this;
        }

        public Builder errors(List<ShipmentUpdateFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentFboUpdateResponse build() {
            return new ShipmentFboUpdateResponse(shipmentId, itemsVersion, shipmentDate, items, errors);
        }
    }
}
