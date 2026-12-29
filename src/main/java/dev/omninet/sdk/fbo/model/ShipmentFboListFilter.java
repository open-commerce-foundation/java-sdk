package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboListFilter {

    @JsonProperty("shipment_ids")
    private final List<String> shipmentIds;
    @JsonProperty("status")
    private final List<ShipmentFboStatus> status;
    @JsonProperty("market_location_ids")
    private final List<String> marketLocationIds;
    @JsonProperty("shipment_date_from")
    private final String shipmentDateFrom;
    @JsonProperty("shipment_date_to")
    private final String shipmentDateTo;
    @JsonProperty("updated_since")
    private final OffsetDateTime updatedSince;
    @JsonProperty("updated_to")
    private final OffsetDateTime updatedTo;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboListFilter(@JsonProperty("shipment_ids") List<String> shipmentIds,
            @JsonProperty("status") List<ShipmentFboStatus> status,
            @JsonProperty("market_location_ids") List<String> marketLocationIds,
            @JsonProperty("shipment_date_from") String shipmentDateFrom,
            @JsonProperty("shipment_date_to") String shipmentDateTo,
            @JsonProperty("updated_since") OffsetDateTime updatedSince,
            @JsonProperty("updated_to") OffsetDateTime updatedTo) {
        this.shipmentIds = shipmentIds;
        this.status = status;
        this.marketLocationIds = marketLocationIds;
        this.shipmentDateFrom = shipmentDateFrom;
        this.shipmentDateTo = shipmentDateTo;
        this.updatedSince = updatedSince;
        this.updatedTo = updatedTo;
    }

    public List<String> shipmentIds() {
        return this.shipmentIds;
    }

    public List<ShipmentFboStatus> status() {
        return this.status;
    }

    public List<String> marketLocationIds() {
        return this.marketLocationIds;
    }

    public String shipmentDateFrom() {
        return this.shipmentDateFrom;
    }

    public String shipmentDateTo() {
        return this.shipmentDateTo;
    }

    public OffsetDateTime updatedSince() {
        return this.updatedSince;
    }

    public OffsetDateTime updatedTo() {
        return this.updatedTo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboListFilter)) {
            return false;
        }
        ShipmentFboListFilter other = (ShipmentFboListFilter) obj;
        return java.util.Objects.equals(this.shipmentIds, other.shipmentIds)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.marketLocationIds, other.marketLocationIds)
                && java.util.Objects.equals(this.shipmentDateFrom, other.shipmentDateFrom)
                && java.util.Objects.equals(this.shipmentDateTo, other.shipmentDateTo)
                && java.util.Objects.equals(this.updatedSince, other.updatedSince)
                && java.util.Objects.equals(this.updatedTo, other.updatedTo);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentIds, this.status, this.marketLocationIds,
                this.shipmentDateFrom, this.shipmentDateTo, this.updatedSince, this.updatedTo);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboListFilter[")
                .append("shipmentIds=").append(this.shipmentIds)
                .append(", status=").append(this.status)
                .append(", marketLocationIds=").append(this.marketLocationIds)
                .append(", shipmentDateFrom=").append(this.shipmentDateFrom)
                .append(", shipmentDateTo=").append(this.shipmentDateTo)
                .append(", updatedSince=").append(this.updatedSince)
                .append(", updatedTo=").append(this.updatedTo)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> shipmentIds;
        private List<ShipmentFboStatus> status;
        private List<String> marketLocationIds;
        private String shipmentDateFrom;
        private String shipmentDateTo;
        private OffsetDateTime updatedSince;
        private OffsetDateTime updatedTo;

        public Builder shipmentIds(List<String> value) {
            this.shipmentIds = value;
            return this;
        }

        public Builder status(List<ShipmentFboStatus> value) {
            this.status = value;
            return this;
        }

        public Builder marketLocationIds(List<String> value) {
            this.marketLocationIds = value;
            return this;
        }

        public Builder shipmentDateFrom(String value) {
            this.shipmentDateFrom = value;
            return this;
        }

        public Builder shipmentDateTo(String value) {
            this.shipmentDateTo = value;
            return this;
        }

        public Builder updatedSince(OffsetDateTime value) {
            this.updatedSince = value;
            return this;
        }

        public Builder updatedTo(OffsetDateTime value) {
            this.updatedTo = value;
            return this;
        }

        public ShipmentFboListFilter build() {
            return new ShipmentFboListFilter(shipmentIds, status, marketLocationIds, shipmentDateFrom,
                    shipmentDateTo, updatedSince, updatedTo);
        }
    }
}
