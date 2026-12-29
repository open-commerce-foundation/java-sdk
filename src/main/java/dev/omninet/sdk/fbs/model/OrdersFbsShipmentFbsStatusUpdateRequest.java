package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentFbsStatusUpdateRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("status")
    private final OrdersFbsShipmentFbsStatusUpdateValue status;
    @JsonProperty("changed_at")
    private final String changedAt;
    @JsonProperty("changed_by")
    private final OrdersFbsShipmentStatusChangedBy changedBy;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentFbsStatusUpdateRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("status") OrdersFbsShipmentFbsStatusUpdateValue status,
            @JsonProperty("changed_at") String changedAt,
            @JsonProperty("changed_by") OrdersFbsShipmentStatusChangedBy changedBy) {
        this.shipmentId = shipmentId;
        this.status = status;
        this.changedAt = changedAt;
        this.changedBy = changedBy;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public OrdersFbsShipmentFbsStatusUpdateValue status() {
        return this.status;
    }

    public String changedAt() {
        return this.changedAt;
    }

    public OrdersFbsShipmentStatusChangedBy changedBy() {
        return this.changedBy;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentFbsStatusUpdateRequest)) {
            return false;
        }
        OrdersFbsShipmentFbsStatusUpdateRequest other = (OrdersFbsShipmentFbsStatusUpdateRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.changedBy, other.changedBy);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.status, this.changedAt, this.changedBy);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentFbsStatusUpdateRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", status=").append(this.status)
                .append(", changedAt=").append(this.changedAt)
                .append(", changedBy=").append(this.changedBy)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsShipmentFbsStatusUpdateRequest.shipmentId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentFbsStatusUpdateRequest.status is required");
        }

        if (changedAt == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsShipmentFbsStatusUpdateRequest.changedAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;
        private OrdersFbsShipmentFbsStatusUpdateValue status;
        private String changedAt;
        private OrdersFbsShipmentStatusChangedBy changedBy;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder status(OrdersFbsShipmentFbsStatusUpdateValue value) {
            this.status = value;
            return this;
        }

        public Builder changedAt(String value) {
            this.changedAt = value;
            return this;
        }

        public Builder changedBy(OrdersFbsShipmentStatusChangedBy value) {
            this.changedBy = value;
            return this;
        }

        public OrdersFbsShipmentFbsStatusUpdateRequest build() {
            return new OrdersFbsShipmentFbsStatusUpdateRequest(shipmentId, status, changedAt, changedBy);
        }
    }
}
