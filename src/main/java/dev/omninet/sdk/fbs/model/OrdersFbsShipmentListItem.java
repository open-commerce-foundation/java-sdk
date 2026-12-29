package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentListItem {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("shipment_date")
    private final String shipmentDate;
    @JsonProperty("status")
    private final OrdersFbsShipmentStatus status;
    @JsonProperty("created_at")
    private final String createdAt;
    @JsonProperty("updated_at")
    private final String updatedAt;
    @JsonProperty("packages_count")
    private final Integer packagesCount;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentListItem(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("shipment_date") String shipmentDate,
            @JsonProperty("status") OrdersFbsShipmentStatus status,
            @JsonProperty("created_at") String createdAt,
            @JsonProperty("updated_at") String updatedAt,
            @JsonProperty("packages_count") Integer packagesCount) {
        this.shipmentId = shipmentId;
        this.marketLocationId = marketLocationId;
        this.shipmentDate = shipmentDate;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.packagesCount = packagesCount;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public String shipmentDate() {
        return this.shipmentDate;
    }

    public OrdersFbsShipmentStatus status() {
        return this.status;
    }

    public String createdAt() {
        return this.createdAt;
    }

    public String updatedAt() {
        return this.updatedAt;
    }

    public Integer packagesCount() {
        return this.packagesCount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentListItem)) {
            return false;
        }
        OrdersFbsShipmentListItem other = (OrdersFbsShipmentListItem) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.shipmentDate, other.shipmentDate)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.packagesCount, other.packagesCount);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.marketLocationId, this.shipmentDate, this.status,
                this.createdAt, this.updatedAt, this.packagesCount);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentListItem[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(", shipmentDate=").append(this.shipmentDate)
                .append(", status=").append(this.status)
                .append(", createdAt=").append(this.createdAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(", packagesCount=").append(this.packagesCount)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentListItem.shipmentId is required");
        }

        if (shipmentDate == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentListItem.shipmentDate is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentListItem.status is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentListItem.createdAt is required");
        }

        if (updatedAt == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentListItem.updatedAt is required");
        }

        if (packagesCount == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentListItem.packagesCount is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;
        private String marketLocationId;
        private String shipmentDate;
        private OrdersFbsShipmentStatus status;
        private String createdAt;
        private String updatedAt;
        private Integer packagesCount;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder shipmentDate(String value) {
            this.shipmentDate = value;
            return this;
        }

        public Builder status(OrdersFbsShipmentStatus value) {
            this.status = value;
            return this;
        }

        public Builder createdAt(String value) {
            this.createdAt = value;
            return this;
        }

        public Builder updatedAt(String value) {
            this.updatedAt = value;
            return this;
        }

        public Builder packagesCount(Integer value) {
            this.packagesCount = value;
            return this;
        }

        public OrdersFbsShipmentListItem build() {
            return new OrdersFbsShipmentListItem(shipmentId, marketLocationId, shipmentDate, status,
                    createdAt, updatedAt, packagesCount);
        }
    }
}
