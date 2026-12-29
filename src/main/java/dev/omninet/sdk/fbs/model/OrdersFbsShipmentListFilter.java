package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentListFilter {

    @JsonProperty("status")
    private final List<OrdersFbsShipmentStatus> status;
    @JsonProperty("updated_since")
    private final String updatedSince;
    @JsonProperty("shipment_ids")
    private final List<String> shipmentIds;
    @JsonProperty("market_location_ids")
    private final List<String> marketLocationIds;
    @JsonProperty("shipment_date_from")
    private final String shipmentDateFrom;
    @JsonProperty("shipment_date_to")
    private final String shipmentDateTo;
    @JsonProperty("updated_to")
    private final String updatedTo;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentListFilter(@JsonProperty("status") List<OrdersFbsShipmentStatus> status,
            @JsonProperty("updated_since") String updatedSince,
            @JsonProperty("shipment_ids") List<String> shipmentIds,
            @JsonProperty("market_location_ids") List<String> marketLocationIds,
            @JsonProperty("shipment_date_from") String shipmentDateFrom,
            @JsonProperty("shipment_date_to") String shipmentDateTo,
            @JsonProperty("updated_to") String updatedTo) {
        this.status = status;
        this.updatedSince = updatedSince;
        this.shipmentIds = shipmentIds;
        this.marketLocationIds = marketLocationIds;
        this.shipmentDateFrom = shipmentDateFrom;
        this.shipmentDateTo = shipmentDateTo;
        this.updatedTo = updatedTo;
    }

    public List<OrdersFbsShipmentStatus> status() {
        return this.status;
    }

    public String updatedSince() {
        return this.updatedSince;
    }

    public List<String> shipmentIds() {
        return this.shipmentIds;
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

    public String updatedTo() {
        return this.updatedTo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentListFilter)) {
            return false;
        }
        OrdersFbsShipmentListFilter other = (OrdersFbsShipmentListFilter) obj;
        return java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.updatedSince, other.updatedSince)
                && java.util.Objects.equals(this.shipmentIds, other.shipmentIds)
                && java.util.Objects.equals(this.marketLocationIds, other.marketLocationIds)
                && java.util.Objects.equals(this.shipmentDateFrom, other.shipmentDateFrom)
                && java.util.Objects.equals(this.shipmentDateTo, other.shipmentDateTo)
                && java.util.Objects.equals(this.updatedTo, other.updatedTo);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.status, this.updatedSince, this.shipmentIds,
                this.marketLocationIds, this.shipmentDateFrom, this.shipmentDateTo, this.updatedTo);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentListFilter[")
                .append("status=").append(this.status)
                .append(", updatedSince=").append(this.updatedSince)
                .append(", shipmentIds=").append(this.shipmentIds)
                .append(", marketLocationIds=").append(this.marketLocationIds)
                .append(", shipmentDateFrom=").append(this.shipmentDateFrom)
                .append(", shipmentDateTo=").append(this.shipmentDateTo)
                .append(", updatedTo=").append(this.updatedTo)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<OrdersFbsShipmentStatus> status;
        private String updatedSince;
        private List<String> shipmentIds;
        private List<String> marketLocationIds;
        private String shipmentDateFrom;
        private String shipmentDateTo;
        private String updatedTo;

        public Builder status(List<OrdersFbsShipmentStatus> value) {
            this.status = value;
            return this;
        }

        public Builder updatedSince(String value) {
            this.updatedSince = value;
            return this;
        }

        public Builder shipmentIds(List<String> value) {
            this.shipmentIds = value;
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

        public Builder updatedTo(String value) {
            this.updatedTo = value;
            return this;
        }

        public OrdersFbsShipmentListFilter build() {
            return new OrdersFbsShipmentListFilter(status, updatedSince, shipmentIds, marketLocationIds,
                    shipmentDateFrom, shipmentDateTo, updatedTo);
        }
    }
}
