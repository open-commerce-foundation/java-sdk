package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentListResponse {

    @JsonProperty("shipments")
    private final List<OrdersFbsShipmentListItem> shipments;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentListResponse(@JsonProperty("shipments") List<OrdersFbsShipmentListItem> shipments,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total) {
        this.shipments = shipments;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<OrdersFbsShipmentListItem> shipments() {
        return this.shipments;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public Long total() {
        return this.total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentListResponse)) {
            return false;
        }
        OrdersFbsShipmentListResponse other = (OrdersFbsShipmentListResponse) obj;
        return java.util.Objects.equals(this.shipments, other.shipments)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipments, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentListResponse[")
                .append("shipments=").append(this.shipments)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    public void validate() {
        if (shipments == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentListResponse.shipments is required");
        }
        if (shipments != null) {
            for (var item2 : shipments) {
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

        private List<OrdersFbsShipmentListItem> shipments;
        private String nextCursor;
        private Long total;

        public Builder shipments(List<OrdersFbsShipmentListItem> value) {
            this.shipments = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public Builder total(Long value) {
            this.total = value;
            return this;
        }

        public OrdersFbsShipmentListResponse build() {
            return new OrdersFbsShipmentListResponse(shipments, nextCursor, total);
        }
    }
}
