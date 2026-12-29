package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboListResponse {

    @JsonProperty("shipments")
    private final List<ShipmentFboListItem> shipments;
    @JsonProperty("next_cursor")
    private final String nextCursor;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboListResponse(@JsonProperty("shipments") List<ShipmentFboListItem> shipments,
            @JsonProperty("next_cursor") String nextCursor) {
        this.shipments = shipments;
        this.nextCursor = nextCursor;
    }

    public List<ShipmentFboListItem> shipments() {
        return this.shipments;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboListResponse)) {
            return false;
        }
        ShipmentFboListResponse other = (ShipmentFboListResponse) obj;
        return java.util.Objects.equals(this.shipments, other.shipments)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipments, this.nextCursor);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboListResponse[")
                .append("shipments=").append(this.shipments)
                .append(", nextCursor=").append(this.nextCursor)
                .append(']').toString();
    }

    public void validate() {
        if (shipments == null) {
            throw new IllegalArgumentException("ShipmentFboListResponse.shipments is required");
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

        private List<ShipmentFboListItem> shipments;
        private String nextCursor;

        public Builder shipments(List<ShipmentFboListItem> value) {
            this.shipments = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public ShipmentFboListResponse build() {
            return new ShipmentFboListResponse(shipments, nextCursor);
        }
    }
}
