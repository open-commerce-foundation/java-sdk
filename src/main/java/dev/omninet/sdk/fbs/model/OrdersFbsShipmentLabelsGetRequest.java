package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentLabelsGetRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("format")
    private final OrdersFbsShipmentLabelFormat format;
    @JsonProperty("size")
    private final OrdersFbsShipmentLabelSize size;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentLabelsGetRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("format") OrdersFbsShipmentLabelFormat format,
            @JsonProperty("size") OrdersFbsShipmentLabelSize size) {
        this.shipmentId = shipmentId;
        this.format = format;
        this.size = size;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public OrdersFbsShipmentLabelFormat format() {
        return this.format;
    }

    public OrdersFbsShipmentLabelSize size() {
        return this.size;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentLabelsGetRequest)) {
            return false;
        }
        OrdersFbsShipmentLabelsGetRequest other = (OrdersFbsShipmentLabelsGetRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.format, other.format)
                && java.util.Objects.equals(this.size, other.size);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.format, this.size);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentLabelsGetRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", format=").append(this.format)
                .append(", size=").append(this.size)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentLabelsGetRequest.shipmentId is required");
        }

        if (format == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentLabelsGetRequest.format is required");
        }

        if (size == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentLabelsGetRequest.size is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;
        private OrdersFbsShipmentLabelFormat format;
        private OrdersFbsShipmentLabelSize size;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder format(OrdersFbsShipmentLabelFormat value) {
            this.format = value;
            return this;
        }

        public Builder size(OrdersFbsShipmentLabelSize value) {
            this.size = value;
            return this;
        }

        public OrdersFbsShipmentLabelsGetRequest build() {
            return new OrdersFbsShipmentLabelsGetRequest(shipmentId, format, size);
        }
    }
}
