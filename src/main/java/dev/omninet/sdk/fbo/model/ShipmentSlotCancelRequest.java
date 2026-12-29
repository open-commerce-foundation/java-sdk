package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentSlotCancelRequest {

    @JsonProperty("reservation_id")
    private final String reservationId;
    @JsonProperty("idempotency_key")
    private final String idempotencyKey;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentSlotCancelRequest(@JsonProperty("reservation_id") String reservationId,
            @JsonProperty("idempotency_key") String idempotencyKey) {
        this.reservationId = reservationId;
        this.idempotencyKey = idempotencyKey;
    }

    public String reservationId() {
        return this.reservationId;
    }

    public String idempotencyKey() {
        return this.idempotencyKey;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentSlotCancelRequest)) {
            return false;
        }
        ShipmentSlotCancelRequest other = (ShipmentSlotCancelRequest) obj;
        return java.util.Objects.equals(this.reservationId, other.reservationId)
                && java.util.Objects.equals(this.idempotencyKey, other.idempotencyKey);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reservationId, this.idempotencyKey);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentSlotCancelRequest[")
                .append("reservationId=").append(this.reservationId)
                .append(", idempotencyKey=").append(this.idempotencyKey)
                .append(']').toString();
    }

    public void validate() {
        if (reservationId == null) {
            throw new IllegalArgumentException("ShipmentSlotCancelRequest.reservationId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String reservationId;
        private String idempotencyKey;

        public Builder reservationId(String value) {
            this.reservationId = value;
            return this;
        }

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public ShipmentSlotCancelRequest build() {
            return new ShipmentSlotCancelRequest(reservationId, idempotencyKey);
        }
    }
}
